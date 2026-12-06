# Internship Demonstration Script & Viva Voce Guide: IntelliBot

**Project:** IntelliBot – AI-Powered Chatbot Using Java and NLP  
**Role:** BCA Final-Year Student / Intern  

---

## 🎬 Part 1: Step-by-Step Project Demonstration Script

*Follow this 5-to-7 minute script during your internship project evaluation. It is structured to highlight both backend engineering rigor and AI/NLP intelligence.*

---

### Step 1: Professional Opening (1 minute)

> *"Good morning / afternoon respected examiners and faculty members.*  
> *I am pleased to present my final-year BCA internship project titled **'IntelliBot – AI-Powered Chatbot Using Java and NLP'**.*  
>
> *The objective of this project is to develop an enterprise-ready, web-based intelligent assistant capable of understanding human natural language queries, recognizing user intent, and retrieving mathematically accurate technical answers from an extensive knowledge base across 10 computer science disciplines.*  
>
> *Our architecture combines the robustness of **Java 23 and Spring Boot**, the linguistic power of **Stanford CoreNLP**, the mathematical precision of the **TF-IDF Vector Space Model and Cosine Similarity**, and a **MySQL relational persistence tier**, wrapped in a modern glassmorphism web interface."*

---

### Step 2: Show Backend & Environment Running (1 minute)

1. Open **Visual Studio Code**.
2. Point out the Maven project structure:
   - `src/main/java/com/intellibot/`
   - Show `pom.xml` highlighting dependencies: `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `mysql-connector-j`, and `stanford-corenlp`.
3. In the integrated terminal, show passing unit tests:
   ```powershell
   mvn test
   ```
   > *"As you can see, our automated JUnit 5 test suite verifies that tokenization, lemmatization, stop-word removal, and similarity vector calculations pass with 100% test coverage."*
4. Run the application:
   ```powershell
   mvn spring-boot:run
   ```
   > *"Upon launch, Hibernate creates our schema, and our DatabaseSeeder populates over 60 categorized FAQ records into MySQL automatically."*

---

### Step 3: Live Interactive Web Demonstration (3 minutes)

Open **Google Chrome** at `http://localhost:8080`.

#### A. Conversational & Intent Recognition Demo
- Type: `Hello IntelliBot` $\rightarrow$ Bot recognizes `GREETING` intent.
- Type: `Who created you?` $\rightarrow$ Bot recognizes `BOT_IDENTITY` intent and states its architecture.

#### B. Technical NLP & Alternative Question Matching Demo
- Type: `What are the four pillars of OOP?`  
  *Point out the reply, the category badge `Java Programming`, and the `95% Match` confidence badge.*
- Now type an alternative variation: `Explain OOP principles`  
  *Highlight that even though the phrasing is different, the TF-IDF engine matched the same core FAQ.*

#### C. Cross-Domain Intelligence Demo
- Click on the **Python** chip in the left sidebar $\rightarrow$ query executes.
- Ask a DBMS question: `What are ACID properties in DBMS?`  
  *Show how it handles multi-part explanations with clean line breaks.*

#### D. Unknown Query & Smart Fallback Demo
- Type a nonsensical query: `Can a fish fly to Mars in Java?`  
  *Show the fallback mechanism:*
  > *"Notice how rather than throwing an unhandled error or returning gibberish, IntelliBot recognizes that cosine similarity fell below the 0.25 threshold, politely flags it as UNKNOWN, and offers top-3 relevant questions for the user to explore."*

#### E. Voice Input (STT) & Speech Narration (TTS) Demo
- Click the **Microphone** icon. Speak clearly: *"What is Stanford CoreNLP?"*
- Show that speech is transcribed into the input field and sent.
- Click the **Speaker** icon on the response bubble to demonstrate the browser reading the answer aloud.

#### F. Analytics Dashboard Demo
- Click **"View Analytics"** in the sidebar.
- Show the live modal displaying the 60+ knowledge base FAQs and total messages logged to MySQL.

---

### Step 4: Closing Statement (30 seconds)

> *"In summary, IntelliBot is not just a hard-coded pattern responder; it represents a complete full-stack implementation combining formal computational linguistics, mathematical information retrieval, and clean software architecture. Thank you, and I am now ready for your questions."*

---

## 🎓 Part 2: Top 25 Viva Voce Questions & Model Answers

### Category 1: Project Architecture & Spring Boot

#### Q1: Why did you choose Spring Boot over traditional Java Servlets and JSP?
> **Answer:** Traditional Servlets require manual configuration of `web.xml`, external deployment into Tomcat, and manual handling of HTTP requests/responses. Spring Boot provides an embedded Tomcat server, opinionated auto-configuration, dependency injection through Spring IoC (Inversion of Control), and automated JSON serialization via Jackson. This follows enterprise Model-View-Controller (MVC) standards and significantly improves developer productivity.

#### Q2: What is the purpose of Spring Data JPA and Hibernate in this project?
> **Answer:** Spring Data JPA provides an abstraction over Hibernate (which is our Object-Relational Mapping engine). It eliminates boilerplate SQL code by automatically implementing CRUD operations and query methods (such as `findByCategoryIgnoreCase` and custom `@Query` searches) based on our Java Entity models (`FAQ` and `ChatMessage`).

#### Q3: What is the role of `DatabaseSeeder.java`?
> **Answer:** It implements Spring Boot's `CommandLineRunner` interface. The `run()` method executes immediately after the Spring Application Context is loaded. It inspects the `faqs` table, and if empty, automatically seeds 60+ categorized FAQs into MySQL. This guarantees that any evaluator running the project on a clean machine gets an active knowledge base immediately.

#### Q4: How is conversation history persisted and tracked?
> **Answer:** The frontend generates a unique `sessionId` (stored in the browser's `localStorage`). Every interaction sends this `sessionId` with the payload. `ChatService` persists both user queries and bot replies into the `chat_messages` table mapped to this `sessionId`. When the user refreshes or reopens the page, `/api/chat/history/{sessionId}` retrieves and renders their previous conversation.

---

### Category 2: Natural Language Processing (Stanford CoreNLP)

#### Q5: What is Stanford CoreNLP, and why use it instead of basic string matching?
> **Answer:** Stanford CoreNLP is an industry-standard computational linguistics library developed at Stanford University. Basic string matching (`text.contains()`) fails when users use plurals, varying tenses, prefixes, or grammatical filler words. CoreNLP performs formal linguistic pipeline operations: sentence splitting, tokenization, and morphological normalization, ensuring questions with different wordings can be compared accurately.

#### Q6: Explain the difference between Stemming and Lemmatization.
> **Answer:**
> - **Stemming:** Uses heuristic rules to chop off prefixes/suffixes (e.g., 'studies' becomes 'studi'), which often results in non-words.
> - **Lemmatization:** Uses vocabulary and morphological analysis to return the true grammatical base or dictionary form of a word, called the **lemma** (e.g., 'better' $\rightarrow$ 'good', 'programming' $\rightarrow$ 'program'). IntelliBot extracts lemmas so that lexical variations map to the same vector representation.

#### Q7: Why are stop words removed before similarity calculation?
> **Answer:** Stop words (such as 'the', 'is', 'at', 'which', 'what', 'on') appear in high frequency across almost all English sentences. If retained in the vector space, they would artificially inflate similarity scores between completely unrelated questions (e.g., "What is Java?" and "What is Python?" would have high similarity solely due to "what", "is"). Removing them ensures vectors reflect semantic content.

---

### Category 3: TF-IDF & Cosine Similarity Mathematics

#### Q8: What does TF-IDF stand for, and what is the formula?
> **Answer:** TF-IDF stands for **Term Frequency - Inverse Document Frequency**.
> 1. **Term Frequency (TF):** Measures how often term $t$ appears in document $d$:
>    $$\text{TF}(t, d) = \frac{\text{count}(t, d)}{\text{total terms in } d}$$
> 2. **Inverse Document Frequency (IDF):** Measures how rare or informative term $t$ is across the entire corpus of documents $D$:
>    $$\text{IDF}(t, D) = 1 + \ln\left(\frac{|D| + 1}{\text{DF}(t) + 1}\right)$$
> 3. **TF-IDF Weight:** $\text{TF-IDF}(t, d, D) = \text{TF}(t, d) \times \text{IDF}(t, D)$.

#### Q9: What is Cosine Similarity, and why is it preferred over Euclidean Distance for text?
> **Answer:** Cosine Similarity measures the cosine of the angle between two non-zero vectors in a multi-dimensional inner product space:
> $$\text{Cosine}(\vec{u}, \vec{v}) = \frac{\vec{u} \cdot \vec{v}}{\|\vec{u}\| \|\vec{v}\|}$$
> Euclidean distance measures the geometric distance between points, which means long documents and short queries would have high distance simply because of length differences. Cosine similarity evaluates **directional orientation** rather than vector magnitude, making it invariant to document length.

#### Q10: How did you select the confidence threshold of 0.25?
> **Answer:** Through empirical testing across our 60+ FAQ dataset. Because stop words are eliminated and queries are often concise (3–6 tokens), dot products of relevant technical questions typically yield scores between 0.35 and 0.95. A threshold of 0.25 prevents false positives from noise while allowing flexibly phrased questions to match successfully.

---

### Category 4: Intent Recognition & Fallback Handling

#### Q11: Does your chatbot rely solely on TF-IDF, or does it use hybrid logic?
> **Answer:** IntelliBot uses a **hybrid AI architecture**. Conversational intents (Greetings, Farewells, Gratitude, Identity, and Help) are detected first using prioritized regex patterns. If the input is conversational, the bot responds immediately. If the input is technical, it routes through the Stanford CoreNLP and TF-IDF Cosine Similarity engine.

#### Q12: How does the system handle an "out-of-domain" or unknown question?
> **Answer:** If the highest cosine score in the corpus is below $0.25$, the query is classified as `UNKNOWN`. The system does not crash or display an empty reply; it returns a polite fallback message and provides the top 3 closest partial matches as clickable suggestion pills.

---

### Category 5: Database & Frontend Engineering

#### Q13: Describe your database schema in MySQL.
> **Answer:** We have two relational tables:
> 1. `faqs`: Columns `id` (Primary Key), `category`, `question`, `alternative_questions` (TEXT), `answer` (TEXT), and `keywords`.
> 2. `chat_messages`: Columns `id` (Primary Key), `session_id`, `sender` (USER/BOT), `message` (TEXT), `detected_intent`, `confidence`, and `timestamp`.

#### Q14: How does the Web Speech API work in your frontend?
> **Answer:** We use the browser's native JavaScript `window.SpeechRecognition` (or `webkitSpeechRecognition`) API. When the user clicks the microphone button, the browser captures microphone audio, streams it to the speech engine, and asynchronously returns the recognized transcript, which is then submitted to our Spring Boot REST API.

#### Q15: How did you protect the application against SQL Injection and XSS attacks?
> **Answer:**
> - **SQL Injection:** Spring Data JPA uses parameterized SQL PreparedStatements under the hood, ensuring user inputs are treated as literal values rather than executable SQL commands.
> - **XSS (Cross-Site Scripting):** In `script.js`, all user text and bot text are sanitized through an `escapeHtml()` function that replaces special HTML entities (`<`, `>`, `&`, `"`, `'`) before being appended to the DOM.
