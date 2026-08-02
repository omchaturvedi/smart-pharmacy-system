# Smart Pharmacy Recommendation System - Full-Stack Monorepo

Welcome to the **Smart Pharmacy Recommendation System**! This repository contains a production-ready web application designed for patients and pharmacists.

## 🏗️ Architecture & Technologies

1. **Frontend**: Interactive Single-Page Web Application (`index.html`, `styles.css`, `app.js`) with modern HSL Dark Mode & Glassmorphism aesthetics.
2. **Backend**: Spring Boot 3.x Java application with Object-Oriented Programming (Inheritance, Polymorphism, Encapsulation, Abstraction, Singleton DB connections, Spring Security JWT, REST APIs, H2 in-memory DB fallback).
3. **Database**: MySQL schema (`database/mysql/schema.sql`) for relational data and MongoDB collection logs (`database/mongodb/sample_logs.json`).
4. **AI Module**: Python Flask NLP service (`ai-module/main.py`) using TF-IDF cosine similarity for symptom-to-medicine matching, with automated Java rule-based fallback.

---

## 🚀 Quick Startup Guide

### 1. Host the Interactive Frontend Website
Launch a local web server from the project root directory:
```powershell
python -m http.server 8000
# OR
npx serve .
```
Then navigate to `http://localhost:8000` in your web browser.

---

### 2. Run the Spring Boot Backend

> [!IMPORTANT]
> Java 21 is required for Spring Boot 3.x. Set the `$env:JAVA_HOME` variable before building with Maven:

```powershell
cd smart-pharmacy-system/backend
$env:JAVA_HOME="C:\Program Files\Java\jdk-21.0.10"
mvn spring-boot:run
```
The REST API server will start at `http://localhost:8080` with H2 In-Memory Database enabled automatically.

---

### 3. Run the Python AI Microservice (Optional NLP Service)
```powershell
cd smart-pharmacy-system/ai-module
pip install -r requirements.txt
python main.py
```
The Python Flask NLP service will start on `http://localhost:5000`.

---

## 📋 End-to-End Workflow Checklist

- [x] **Patient Symptom Intake & AI Recommendation**
- [x] **Clinical Safety Contraindications & Emergency Red-Flag Referral**
- [x] **Multi-Pharmacy Price & Delivery Speed Comparison**
- [x] **Digital Prescription Drag & Drop Verification**
- [x] **Payment Gateway & Atomic Inventory Stock Decrement**
- [x] **Real-Time Order Tracking Pipeline**
- [x] **Printable Tax Invoice & PDF Bill Generation**
- [x] **Relational DB & SQL Query Simulator**
- [x] **OOP Blueprint & System Flowchart**
