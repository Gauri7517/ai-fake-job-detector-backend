# 🤖 AI Fake Job Detector

An AI-powered web application that helps users identify fake or suspicious job postings by analyzing job descriptions and providing a detailed risk assessment.

🌐 **Live Demo:** https://ai-fake-job-detector-frontend.vercel.app

---

## 📌 Overview

AI Fake Job Detector is a web application designed to help job seekers identify fraudulent job postings before applying. The system analyzes job descriptions, detects suspicious patterns, calculates a risk score, and provides recommendations to help users make informed decisions.

The application follows a modern client-server architecture where the React frontend communicates with the Spring Boot backend through REST APIs, while MySQL is used to store analysis data.

---

## ✨ Features

- 🔍 Analyze job descriptions for fake job indicators
- 🚩 Detect suspicious job patterns
- 📊 Generate detailed risk analysis
- 📈 Interactive dashboard
- 📝 Store previous analysis history
- ⚡ RESTful API architecture
- 📱 Responsive user interface
- 🗄️ MySQL database integration

---

## 🛠️ Tech Stack

### Frontend
- React.js
- Vite
- JavaScript
- CSS
- Axios

### Backend
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Maven

### Database
- MySQL

### Tools
- Git
- GitHub
- VS Code
- IntelliJ IDEA
- Postman

---

## 🏗️ Architecture

```text
                React Frontend
                       │
                 REST API Calls
                       │
                       ▼
              Spring Boot Backend
                       │
              Business Logic Layer
                       │
                Spring Data JPA
                       │
                       ▼
                 MySQL Database
```

---

## 📂 Project Structure

```text
Backend
│
├── controller
├── service
├── repository
├── model
├── detector
├── validator
├── config
└── resources

Frontend
│
├── src
│   ├── components
│   ├── pages
│   ├── services
│   ├── utils
│   └── assets
│
└── public
```

---

## 🔄 Workflow

1. User enters a job description.
2. React frontend sends the request to the Spring Boot backend.
3. Backend validates the input.
4. Detection logic analyzes the job description.
5. Risk score and recommendations are generated.
6. Analysis is stored in MySQL.
7. Results are returned to the frontend.
8. User can view the detailed analysis and dashboard.

---

## ⚙️ Backend Setup

```bash
git clone https://github.com/Gauri7517/ai-fake-job-detector-backend.git

cd ai-fake-job-detector-backend

mvn clean install

mvn spring-boot:run
```

Backend runs on:

```
http://localhost:8080
```

---

## ⚙️ Frontend Setup

```bash
git clone https://github.com/Gauri7517/ai-fake-job-detector-frontend.git

cd ai-fake-job-detector-frontend

npm install

npm run dev
```

Frontend runs on:

```
http://localhost:5173
```

---

## 🗄️ Database Configuration

Configure your MySQL database in the Spring Boot configuration.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/fake_job_detector
spring.datasource.username=root
spring.datasource.password=your_password
```

---

## 📸 Screenshots

Add screenshots of:

- 🏠 Home Page
- 🔍 Job Analysis Page
- 📊 Dashboard
- 📜 Analysis History

---

## 🚀 Future Enhancements

- Company Verification
- Resume Compatibility Checker
- Job URL Analysis
- AI-based Company Trust Score
- Email Scam Detection
- Analytics Dashboard
- Export Analysis Report

---

## 👩‍💻 Developer

**Gauri Thokal**

- GitHub: https://github.com/Gauri7517
- Live Demo: https://ai-fake-job-detector-frontend.vercel.app

---

## ⭐ Support

If you found this project useful, please consider giving it a ⭐ on GitHub.
