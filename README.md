# Online Job Portal with AI Skill Matching

A full-stack, AI-powered online job portal that seamlessly connects leading employers with top candidates. Key to the platform is its intelligent skill-matching engine, powered by FastAPI and Scikit-Learn (TF-IDF and Cosine Similarity), which provides an automated percentage score to show how well a candidate's skills align with an employer's job requirements.

## Key Technologies Used
- **Backend**: Java, Spring Boot, Spring Data JPA, Hibernate, REST APIs
- **Database**: MySQL 8+
- **AI Microservice**: Python, FastAPI, Scikit-Learn, Pandas, Numpy, Pydantic, Uvicorn
- **Frontend**: HTML5, CSS3, JavaScript, Bootstrap 5

## Features

*   **Employer Dashboard**: Allows employers to register, post jobs specifying required skills, and review applicants sorted by AI match scores.
*   **Candidate Dashboard**: Allows candidates to sign up, list their skills, browse available jobs, and submit 1-click applications.
*   **AI Match Scoring**: When a candidate applies to a position, the backend transparently triggers the Python FastAPI microservice to generate an NLP-based match score using TF-IDF and Cosine Similarity arrays.
*   **Responsive UI**: Modern, clean "glassmorphism" aesthetic built purely with vanilla CSS and Bootstrap components.

## Project Structure

*   **/backend**: Houses the Spring Boot Java application (Controllers, Services, Repositories, DTOs, and Models).
*   **/fastapi-service**: Contains the Python microservice responsible for the NLP matching AI.
*   **/frontend**: Contains the static HTML pages, CSS files, and modular JavaScript API handlers that compose the browser interface.

## Prerequisites

1.  **Java JDK 17** or higher installed and configured on your path (`JAVA_HOME`).
2.  **MySQL Server** running on `localhost:3306` with the username `root` and password `root`.
3.  **Python 3.8+** installed with pip.

## Setup Instructions

### 1. Database Initialization
Spring Boot handles DDL updates automatically, but ensure a database schema exists using your preferred SQL tool:
```sql
CREATE DATABASE jobportal;
```

### 2. Start the FastAPI Service
Navigate into the `fastapi-service` folder. Create a virtual environment, install the dependencies, and start the development server running on port `8000`:
```bash
cd fastapi-service

# Create virtual environment
python -m venv venv

# Activate (Windows)
.\venv\Scripts\Activate.ps1

# Install required packages
pip install -r requirements.txt

# Start the uvicorn server
uvicorn main:app --host 0.0.0.0 --port 8000
```

### 3. Start the Spring Boot Backend API
Open a new terminal and navigate into the `backend` folder. Start the Spring Boot process (port `8080`):
```bash
cd backend

# Use the maven wrapper to start the application
.\mvnw spring-boot:run
```

### 4. Launch the Frontend
No build step or Node.js server is required for the frontend. Simply open the `index.html` file located in the `frontend` folder using any modern browser (Chrome, Firefox, Edge, etc.). 

*Note: For the best local testing experience, you can serve the frontend folder via a simple web server e.g., `python -m http.server 3000` or the VSCode Live Server extension.*
