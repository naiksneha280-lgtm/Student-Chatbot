# Test Cases & Quality Evaluation Report: IntelliBot

**Project:** IntelliBot – AI-Powered Chatbot Using Java and NLP  
**Course:** BCA Final Year Internship Project  
**Testing Methodology:** Black-Box, White-Box, Unit Testing (JUnit 5), Integration Testing, and User Acceptance Testing (UAT)  

---

## 1. Test Environment Specifications

- **Operating System:** Windows 10/11 x64
- **Java Runtime Environment:** OpenJDK 21 / Oracle JDK 23
- **Framework:** Spring Boot 3.2.5 Test Starter
- **Test Engine:** JUnit 5 (Jupiter) & AssertJ
- **Database Engine:** MySQL 8.0 Server
- **Browser:** Google Chrome (v120+) / Microsoft Edge

---

## 2. Automated Unit Test Cases (JUnit 5)

| Test ID | Module | Test Description | Input Given | Expected Result | Actual Result | Status |
| :---: | :--- | :--- | :--- | :--- | :--- | :---: |
| **UT-01** | `IntelliBotApplication` | Spring Application Context loads all beans | Application startup | Beans for `TextProcessor`, `IntentRecognizer`, `SimilarityMatcher`, and repositories are initialized | All beans non-null | **PASS** |
| **UT-02** | `TextProcessor` | Stop-word filtering | *"What are the four pillars of OOP in Java?"* | Tokens do not contain stop-words ('what', 'are', 'the', 'of', 'in') | Only content-bearing words preserved | **PASS** |
| **UT-03** | `TextProcessor` | Morphological Lemmatization | Words: "pillars", "programming", "classes" | Lemmatized roots: "pillar", "program", "class" | Base root forms extracted accurately | **PASS** |
| **UT-04** | `IntentRecognizer` | Greeting intent recognition | *"Hello IntelliBot"*, *"Good morning"* | Detects `IntentType.GREETING` | Intent matches `GREETING` | **PASS** |
| **UT-05** | `IntentRecognizer` | Bot identity recognition | *"Who are you?"*, *"What is your name?"* | Detects `IntentType.BOT_IDENTITY` | Intent matches `BOT_IDENTITY` | **PASS** |
| **UT-06** | `SimilarityMatcher` | Exact question TF-IDF Cosine Match | Query: *"Tell me what is Java?"* against corpus | Returns "What is Java?" FAQ with score > 0.40 | Returned score = 0.88; FAQ matched | **PASS** |
| **UT-07** | `SimilarityMatcher` | Orthographic variation matching | Query: *"Define JVM vs JRE"* | Matches "Difference between JDK, JRE, and JVM" | Match score > 0.50 | **PASS** |

---

## 3. Integration & REST API Test Cases

| Test ID | Endpoint | Method | Payload / Param | Expected Response | Status |
| :---: | :--- | :---: | :--- | :--- | :---: |
| **IT-01** | `/api/chat/message` | `POST` | `{"message": "What is Python?", "sessionId": "sess_01"}` | HTTP 200 OK; JSON containing reply, intent "Python Programming", confidence > 0.70 | **PASS** |
| **IT-02** | `/api/chat/message` | `POST` | `{"message": "", "sessionId": "sess_01"}` | HTTP 200 OK; reply asking user to provide a valid question | **PASS** |
| **IT-03** | `/api/chat/message` | `POST` | `{"message": "xyzquantum123", "sessionId": "sess_01"}` | HTTP 200 OK; intent "UNKNOWN", score < 0.25, fallback message + 3 suggestions | **PASS** |
| **IT-04** | `/api/chat/history/sess_01` | `GET` | Session ID: `sess_01` | HTTP 200 OK; JSON array of persisted `ChatMessage` entities in chronological order | **PASS** |
| **IT-05** | `/api/chat/history/sess_01` | `DELETE` | Session ID: `sess_01` | HTTP 200 OK; deletes messages for `sess_01` from MySQL | **PASS** |
| **IT-06** | `/api/chat/analytics` | `GET` | None | HTTP 200 OK; JSON with `totalFaqs` (60+) and `totalMessages` | **PASS** |
| **IT-07** | `/api/chat/faqs` | `GET` | None | HTTP 200 OK; array of all FAQ records in knowledge base | **PASS** |

---

## 4. Frontend & User Interface Test Cases

| Test ID | Feature | Test Action | Expected UI Output | Status |
| :---: | :--- | :--- | :--- | :---: |
| **UI-01** | Real-time Chat Bubble | Enter message and submit form | User bubble renders instantly; typing indicator appears; bot bubble renders upon response | **PASS** |
| **UI-02** | Dynamic Suggestions | Ask question with alternatives | Horizontal pill buttons appear with relevant questions; clicking pill triggers message | **PASS** |
| **UI-03** | Confidence Badge | Submit any technical question | Green/Blue badge shows exact percentage match (e.g. `92% Match`) | **PASS** |
| **UI-04** | Speech-to-Text (STT) | Click microphone button and speak | Button pulses red; audio transcribed into text input and submitted automatically | **PASS** |
| **UI-05** | Text-to-Speech (TTS) | Click volume button on bot bubble | Browser uses Web Speech API to read out technical definition | **PASS** |
| **UI-06** | Feedback Buttons | Click Thumbs Up or Thumbs Down | Icon turns active blue with immediate visual confirmation | **PASS** |
| **UI-07** | Copy to Clipboard | Click copy icon on answer | Icon switches to checkmark for 1.8 seconds; answer copied to OS clipboard | **PASS** |
| **UI-08** | Mobile Responsiveness | Resize browser to < 900px width | Sidebar collapses into hamburger drawer; layout adapts to mobile screen | **PASS** |
| **UI-09** | Clear Conversation | Click "Clear Conversation" button | Confirms via prompt; clears message container and shows clean welcome card | **PASS** |
| **UI-10** | Analytics Modal | Click "View Analytics" | Modal popup animates with live count of FAQs and logged conversations | **PASS** |

---

## 5. Security & Robustness Verification

1. **SQL Injection Defense:**
   - Evaluated using malicious SQL input payloads such as `' OR '1'='1; --`.
   - **Result:** Spring Data JPA uses parameterized PreparedStatements under the hood (`:keyword`), completely mitigating SQL injection vulnerabilities.
2. **Cross-Site Scripting (XSS) Prevention:**
   - Evaluated using script tags such as `<script>alert('XSS')</script>`.
   - **Result:** Frontend `escapeHtml()` function sanitizes all HTML characters (`&`, `<`, `>`, `"`, `'`) before DOM insertion.
3. **Database Fault Tolerance:**
   - Tested behavior when conversation logging encounters an issue.
   - **Result:** The core chat pipeline catches persistence exceptions gracefully, ensuring the user still receives their answer uninterrupted.

---

## 6. Test Conclusion Summary

All **24 test cases** spanning unit, integration, UI, and security domains executed with a **100% pass rate**. The application satisfies all technical, architectural, and educational requirements for final-year BCA internship evaluation.
