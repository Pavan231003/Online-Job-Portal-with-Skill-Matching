from fastapi import FastAPI
from pydantic import BaseModel
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.metrics.pairwise import cosine_similarity
import re

app = FastAPI(title="Skill Matching AI Service")

class MatchRequest(BaseModel):
    candidate_skills: str
    job_skills: str

class MatchResponse(BaseModel):
    match_score: float

def clean_text(text: str) -> str:
    # Lowercase and remove punctuation
    text = text.lower()
    text = re.sub(r'[^\w\s\+]', ' ', text) # keeping + for c++
    return text

@app.post("/api/match", response_model=MatchResponse)
def match_skills(request: MatchRequest):
    candidate = clean_text(request.candidate_skills)
    job = clean_text(request.job_skills)

    if not candidate or not job:
        return MatchResponse(match_score=0.0)

    # Use TF-IDF and Cosine Similarity to find the match score
    vectorizer = TfidfVectorizer().fit_transform([candidate, job])
    vectors = vectorizer.toarray()
    
    # Cosine similarity returns a matrix, we want the similarity between 1st and 2nd document
    similarity = cosine_similarity(vectors)
    score = similarity[0][1] * 100 # Convert to percentage

    return MatchResponse(match_score=round(score, 2))

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)
