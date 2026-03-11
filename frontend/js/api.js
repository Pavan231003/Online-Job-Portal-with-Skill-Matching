const API_BASE = 'http://localhost:8080/api';

// Store user session in localStorage
function setUserSession(user) {
    localStorage.setItem('user', JSON.stringify(user));
}

function getUserSession() {
    const user = localStorage.getItem('user');
    return user ? JSON.parse(user) : null;
}

function logout() {
    localStorage.removeItem('user');
    window.location.href = 'index.html';
}

function checkAuth(role) {
    const user = getUserSession();
    if (!user) {
        window.location.href = 'login.html';
    } else if (role && user.role !== role) {
        // Redirection based on actual role if trying to access wrong dashboard
        if (user.role === 'EMPLOYER') window.location.href = 'employer_dashboard.html';
        else if (user.role === 'CANDIDATE') window.location.href = 'candidate_dashboard.html';
    }
}

function formatSkillsList(skillsStr) {
    if (!skillsStr) return '';
    return skillsStr.split(',').map(s => `<span class="badge bg-secondary me-1">${s.trim()}</span>`).join('');
}
