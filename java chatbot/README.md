# IntelliBot – AI-Powered Chatbot Using Java and NLP

**Academic Level:** Final-Year BCA Internship Project  
**Author:** Final-Year BCA Student  
**Technologies:** Java 23, Spring Boot 3.x, Stanford CoreNLP, TF-IDF, Cosine Similarity, MySQL 8.0, HTML5, CSS3, JavaScript  

---

## 📖 1. Project Abstract

**IntelliBot** is an enterprise-grade, web-based conversational AI chatbot engineered using **Java (JDK 23)** and **Spring Boot**. The application understands natural language queries, identifies user conversational intent, and retrieves high-accuracy technical answers from a knowledge base of over 60+ FAQs across 10 technical domains. 

Unlike naive pattern-matching bots, IntelliBot applies formal computational linguistics:
1. **Linguistic Preprocessing:** Stanford CoreNLP for sentence splitting, tokenization, lemmatization, and stop-word filtering.
2. **Mathematical Vectorization:** Term Frequency - Inverse Document Frequency (TF-IDF) representation.
3. **Semantic Matching:** Cosine Similarity calculation with confidence scoring.
4. **Interactive Web Interface:** Modern deep-navy glassmorphism dashboard, speech-to-text voice recognition, text-to-speech audio responses, and dynamic suggested questions.
5. **Relational Persistence:** MySQL 8.0 with Spring Data JPA for chat history, feedback, and knowledge base management.

---

## 🛠️ 2. Technology Stack & Prerequisites

| Layer | Technology | Version | Purpose |
| :--- | :--- | :--- | :--- |
| **Language** | Java (JDK) | 17 / 21 / 23 | Core programming language |
| **Framework** | Spring Boot | 3.2.5 | Microservice / Web backend & REST APIs |
| **NLP Engine** | Stanford CoreNLP | 4.5.7 | Tokenization, lemmatization, linguistic analysis |
| **Information Retrieval** | Custom TF-IDF Engine | - | Document frequency weighting & Cosine Similarity |
| **Database** | MySQL Server | 8.0+ | Relational persistence for FAQs & conversation logs |
| **ORM** | Spring Data JPA / Hibernate | 6.x | Database abstraction and entity mapping |
| **Frontend** | HTML5, CSS3, Vanilla JS | ES6+ | Modern responsive UI, Web Speech API |
| **Build Tool** | Apache Maven | 3.9+ | Dependency management and build packaging |

---

## 🏗️ 3. System Architecture

```mermaid
flowchart TD
    User([User / Browser]) <--> |HTTP / JSON REST API| WebUI[Modern Glassmorphism UI]
    WebUI <--> |POST /api/chat/message| Controller[ChatController]
    Controller <--> Service[ChatService]
    
    subgraph "NLP & Mathematical Retrieval Layer"
        Service --> IntentRec[IntentRecognizer\nPattern & Rule Matching]
        Service --> TextProc[TextProcessor\nStanford CoreNLP Pipeline]
        TextProc --> SimMatcher[SimilarityMatcher\nTF-IDF & Cosine Similarity Engine]
    end
    
    subgraph "Data Persistence Layer"
        Service <--> FAQRepo[FAQRepository]
        Service <--> ChatRepo[ChatMessageRepository]
        FAQRepo <--> MySQL[(MySQL 8.0 Database\nintellibot_db)]
        ChatRepo <--> MySQL
    end
```

---

## ⚙️ 4. Quick Start Guide (Windows PowerShell)

### Step 1: Clone or Open Project
Open VS Code and navigate to `D:\java chatbot`:
```powershell
cd "D:\java chatbot"
```

### Step 2: Configure MySQL Database
Open `src/main/resources/application.properties` and verify your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/intellibot_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root   # <-- Change to your MySQL root password if different
```

*(Note: The database `intellibot_db` will be created automatically by MySQL on first startup!)*

### Step 3: Run the Application
Open your terminal in VS Code (`Ctrl + ~`) and execute:
```powershell
mvn spring-boot:run
```
Or click the **Run** button directly above the `main` method in `IntelliBotApplication.java`.

### Step 4: Open in Web Browser
Open Google Chrome or Microsoft Edge and navigate to:
```
http://localhost:8080
```

---

## 🧪 5. Running Automated Unit Tests
To execute all automated JUnit 5 NLP and Similarity tests:
```powershell
mvn test
```

---

## 📡 6. REST API Endpoints

| Method | Endpoint | Description | Sample Payload |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/chat/message` | Process message with NLP & TF-IDF | `{"message": "What is Java?", "sessionId": "abc-123"}` |
| `GET` | `/api/chat/history/{sessionId}` | Retrieve full chat history | None |
| `DELETE` | `/api/chat/history/{sessionId}` | Clear session chat history | None |
| `GET` | `/api/chat/analytics` | Fetch total FAQs & message counts | None |
| `GET` | `/api/chat/faqs` | Knowledge base explorer | None |
| `POST` | `/api/chat/faqs` | Add new question & answer | `{"category": "Java", "question": "...", "answer": "..."}` |

---

## 🎓 7. Top Internship Viva Questions & Model Answers

### Q1: What is the role of Stanford CoreNLP in your project?
> **Answer:** Stanford CoreNLP provides linguistic preprocessing. It performs sentence boundary detection, tokenization (splitting text into distinct word units), text normalization, and lemmatization (reducing inflected words like 'programming' to their base root lemma 'program'). This ensures syntactic variations of user input map cleanly to knowledge base tokens.

### Q2: How does your TF-IDF and Cosine Similarity matching work?
> **Answer:** 
> - **TF (Term Frequency):** Measures the density of a word within a question: $\text{TF}(t, d) = \frac{\text{count}(t, d)}{\text{total terms in } d}$.
> - **IDF (Inverse Document Frequency):** Penalizes ubiquitous words and rewards rare, content-rich terms: $\text{IDF}(t) = \ln(1 + \frac{N + 1}{\text{DF}(t) + 1}) + 1$.
> - **Cosine Similarity:** Computes the cosine of the angle between the user query vector $\vec{u}$ and document vector $\vec{v}$:
>   $$\text{Cosine}(\vec{u}, \vec{v}) = \frac{\vec{u} \cdot \vec{v}}{\|\vec{u}\| \|\vec{v}\|}$$
> The candidate question with the highest cosine score above our confidence threshold ($0.25$) is returned to the user.

### Q3: What happens when a user asks an unknown question?
> **Answer:** When maximum cosine similarity falls below our confidence threshold ($0.25$), IntelliBot gracefully flags the query as `UNKNOWN`. Rather than failing abruptly, it delivers an intelligent fallback response alongside dynamic alternative questions based on the closest partial matches.

### Q4: Why use Spring Boot instead of traditional Servlets?
> **Answer:** Spring Boot provides dependency injection, automated configuration, an embedded Tomcat HTTP container, and seamless integration with Spring Data JPA. This drastically reduces boilerplate code while adhering to enterprise design patterns like Model-View-Controller (MVC) and Service-Repository layering.
