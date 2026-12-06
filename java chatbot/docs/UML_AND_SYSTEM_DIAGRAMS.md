# System Diagrams & UML Specifications: IntelliBot

**Project:** IntelliBot – AI-Powered Chatbot Using Java and NLP  
**Course:** BCA Final Year Internship Project  

---

## 1. System Architecture Diagram

```mermaid
flowchart TB
    subgraph ClientLayer ["Client / Presentation Layer"]
        Browser["Modern Web Browser (Chrome/Edge/Firefox)"]
        UI["Glassmorphism Web Dashboard\n(HTML5, CSS3, JavaScript ES6)"]
        Speech["Web Speech API (STT Voice Input & TTS Narration)"]
        Browser --- UI
        Browser --- Speech
    end

    subgraph APILayer ["Controller / API Layer"]
        Controller["ChatController (@RestController)\n/api/chat/**"]
    end

    subgraph ServiceLayer ["Business Logic & NLP Layer"]
        ChatService["ChatService (@Service)\nSession & Dialog Management"]
        TextProc["TextProcessor (@Component)\nStanford CoreNLP (Tokenization, Lemmatization)"]
        IntentRec["IntentRecognizer (@Component)\nRule-Based & Regex Pattern Matching"]
        SimMatcher["SimilarityMatcher (@Component)\nTF-IDF & Cosine Similarity Engine"]
        
        ChatService --> IntentRec
        ChatService --> TextProc
        TextProc --> SimMatcher
    end

    subgraph PersistenceLayer ["Data Access & ORM Layer"]
        FAQRepo["FAQRepository (Spring Data JPA)"]
        ChatRepo["ChatMessageRepository (Spring Data JPA)"]
        Hibernate["Hibernate 6.x ORM Engine"]
        FAQRepo --> Hibernate
        ChatRepo --> Hibernate
    end

    subgraph DatabaseLayer ["Database Storage Layer"]
        MySQL[("MySQL 8.0 Server\nDatabase: intellibot_db")]
        Tables["Tables: faqs, chat_messages"]
        Hibernate --> MySQL
        MySQL --- Tables
    end

    UI -->|"HTTP POST /api/chat/message (JSON)"| Controller
    Controller --> ChatService
    ChatService --> FAQRepo
    ChatService --> ChatRepo
```

---

## 2. Data Flow Diagrams (DFD)

### Level 0 DFD (Context Diagram)

```mermaid
flowchart LR
    User((User / Student)) -->|"1. Natural Language Query / Voice Input"| IntelliBot["[0.0] IntelliBot System (Java + CoreNLP + MySQL)"]
    IntelliBot -->|"2. Contextual Answer + Confidence Score + Suggestions"| User
    Admin((Intern / Admin)) -->|"3. FAQ Management & Analytics Request"| IntelliBot
    IntelliBot -->|"4. System Statistics & Knowledge Base Records"| Admin
```

---

### Level 1 DFD (Subsystem Level)

```mermaid
flowchart TD
    User((User)) -->|"1. User Message"| P1["[1.0] Input Reception & Session Validation"]
    P1 -->|"Clean String"| P2["[2.0] Intent Classification"]
    
    P2 -->|"Conversational Intent (Greeting/Farewell/Help)"| P3["[3.0] Rule-Based Response Generator"]
    P2 -->|"Technical Query"| P4["[4.0] NLP Preprocessing & Stanford CoreNLP"]
    
    P4 -->|"Tokens & Lemmas"| P5["[5.0] TF-IDF & Cosine Similarity Engine"]
    
    D1[("D1: FAQs Knowledge Base")] -->|"Corpus Documents"| P5
    
    P5 -->|"Best Match FAQ or Fallback"| P6["[6.0] Response Assembly & Suggestions"]
    P3 --> P6
    
    P6 -->|"Log Conversation"| D2[("D2: Chat Messages Log")]
    P6 -->|"JSON Response (Reply, Score, Suggestions)"| User
```

---

### Level 2 DFD (NLP & Matching Engine)

```mermaid
flowchart TD
    Query["Raw User Query String"] --> Step1["[4.1] Case Normalization & Noise Removal"]
    Step1 --> Step2["[4.2] Stanford CoreNLP Tokenization & Sentence Splitting"]
    Step2 --> Step3["[4.3] Stop-Word Removal (50+ English Stop Words)"]
    Step3 --> Step4["[4.4] Lemmatization / Morphological Root Extraction"]
    Step4 --> Step5["[5.1] Term Frequency (TF) Calculation for Query Vector"]
    
    Corpus["FAQ Repository Variations"] --> Step6["[5.2] Corpus Document Frequency (DF) & Smoothed IDF"]
    Step5 --> Step7["[5.3] Query TF-IDF Vector Construction"]
    Step6 --> Step8["[5.4] FAQ Candidate TF-IDF Vector Construction"]
    
    Step7 --> Step9["[5.5] Cosine Dot Product & Norms Calculation"]
    Step8 --> Step9
    
    Step9 --> Step10{"Cosine Score >= Threshold (0.25)?"}
    Step10 -->|"Yes"| MatchFound["Select Top FAQ Answer + Category + Score"]
    Step10 -->|"No"| Fallback["Flag UNKNOWN + Compile Top 3 Nearest Suggestions"]
```

---

## 3. UML Use Case Diagram

```mermaid
flowchart LR
    subgraph IntelliBotSystem ["IntelliBot System Boundary"]
        UC1((Ask Technical Question))
        UC2((Use Voice Input STT))
        UC3((Listen to Audio Reply TTS))
        UC4((Select Suggested Question))
        UC5((Filter by Domain Topic))
        UC6((Clear Chat History))
        UC7((View Real-Time Analytics))
        UC8((Provide Response Feedback))
        UC9((Add/Manage FAQs))
    end

    User((User / Student))
    Admin((System Admin / Intern))

    User --> UC1
    User --> UC2
    User --> UC3
    User --> UC4
    User --> UC5
    User --> UC6
    User --> UC8

    Admin --> UC7
    Admin --> UC9
    Admin --> UC6
```

---

## 4. UML Class Diagram

```mermaid
classDiagram
    class IntelliBotApplication {
        +main(args: String[])$ void
    }

    class ChatController {
        -chatService: ChatService
        -faqRepository: FAQRepository
        +sendMessage(request: ChatRequest) ResponseEntity~ChatResponse~
        +getHistory(sessionId: String) ResponseEntity~List~ChatMessage~~
        +clearHistory(sessionId: String) ResponseEntity~Map~
        +getAnalytics() ResponseEntity~Map~
        +getAllFaqs() ResponseEntity~List~FAQ~~
        +addFaq(faq: FAQ) ResponseEntity~FAQ~
    }

    class ChatService {
        -faqRepository: FAQRepository
        -chatMessageRepository: ChatMessageRepository
        -intentRecognizer: IntentRecognizer
        -similarityMatcher: SimilarityMatcher
        -SIMILARITY_THRESHOLD: double
        +processUserMessage(request: ChatRequest) ChatResponse
        +getSessionHistory(sessionId: String) List~ChatMessage~
        +clearHistory(sessionId: String) void
        +getAnalytics() Map~String, Object~
        -getFallbackSuggestions(category: String) List~String~
    }

    class IntentRecognizer {
        -PATTERN_INTENTS: Map~Pattern, IntentType~
        +recognizeIntent(rawText: String) IntentType
        +detectCategory(text: String) String
    }

    class TextProcessor {
        -pipeline: StanfordCoreNLP
        -stopWords: Set~String~
        -coreNlpInitialized: boolean
        +processText(text: String) List~String~
        +lemmatize(word: String) String
        -isValidToken(token: String) boolean
        -fallbackTokenize(text: String) List~String~
    }

    class SimilarityMatcher {
        -textProcessor: TextProcessor
        +findBestMatch(userQuery: String, faqList: List~FAQ~, threshold: double) MatchResult
        -computeTfIdfVector(tokens: List~String~, dfMap: Map, totalDocs: int) Map~String, Double~
        -computeCosineSimilarity(v1: Map, v2: Map) double
    }

    class FAQ {
        -id: Long
        -category: String
        -question: String
        -alternativeQuestions: String
        -answer: String
        -keywords: String
        +getAllQuestionVariations() List~String~
        +gettersAndSetters()
    }

    class ChatMessage {
        -id: Long
        -sessionId: String
        -sender: String
        -message: String
        -detectedIntent: String
        -confidence: Double
        -timestamp: LocalDateTime
        +gettersAndSetters()
    }

    class FAQRepository {
        <<interface>>
        +findByCategoryIgnoreCase(category: String) List~FAQ~
        +searchByKeyword(keyword: String) List~FAQ~
    }

    class ChatMessageRepository {
        <<interface>>
        +findBySessionIdOrderByTimestampAsc(sessionId: String) List~ChatMessage~
        +deleteBySessionId(sessionId: String) void
    }

    ChatController --> ChatService
    ChatService --> FAQRepository
    ChatService --> ChatMessageRepository
    ChatService --> IntentRecognizer
    ChatService --> SimilarityMatcher
    SimilarityMatcher --> TextProcessor
    FAQRepository ..> FAQ
    ChatMessageRepository ..> ChatMessage
```

---

## 5. UML Sequence Diagram (Chat Message Execution Flow)

```mermaid
sequenceDiagram
    autonumber
    actor User as User Browser
    participant Controller as ChatController
    participant Service as ChatService
    participant Intent as IntentRecognizer
    participant NLP as TextProcessor (CoreNLP)
    participant Matcher as SimilarityMatcher
    participant DB as MySQL (JPA Repositories)

    User->>Controller: POST /api/chat/message {message, sessionId}
    Controller->>Service: processUserMessage(request)
    Service->>Intent: recognizeIntent(message)
    Intent-->>Service: IntentType (e.g. TECHNICAL_QUERY)
    
    alt is Conversational Intent (GREETING / IDENTITY / FAREWELL)
        Service->>Service: Build conversational response directly
    else is Technical Query
        Service->>DB: faqRepository.findAll()
        DB-->>Service: List<FAQ> (60+ records)
        Service->>Matcher: findBestMatch(message, faqs, 0.25)
        Matcher->>NLP: processText(query)
        NLP-->>Matcher: queryTokens & lemmas
        Matcher->>Matcher: Compute TF-IDF vectors & Cosine angles
        Matcher-->>Service: MatchResult(FAQ, score, suggestions)
    end

    Service->>DB: chatMessageRepository.save(userMsg & botMsg)
    Service-->>Controller: ChatResponse(reply, intent, confidence, suggestions)
    Controller-->>User: 200 OK JSON payload
    User->>User: Render message bubble + confidence tag + suggestion pills
```

---

## 6. UML State Machine Diagram (Chatbot Lifecycle)

```mermaid
stateDiagram-v2
    [*] --> Idle: Application Start & Seeding Complete
    
    Idle --> ProcessingInput: User types query / voice input
    ProcessingInput --> IntentClassification: Normalize input string
    
    state IntentClassification {
        [*] --> CheckRegex: Check Greeting / Identity / Help
        CheckRegex --> MatchIntent: Pattern Match Found
        CheckRegex --> FallbackTechnical: No Conversational Match
    }

    IntentClassification --> DirectResponse: Conversational Intent
    IntentClassification --> NLPPreprocessing: Technical Query
    
    state NLPPreprocessing {
        [*] --> Tokenize: Stanford CoreNLP token splitting
        Tokenize --> RemoveStopWords: Filter grammatical noise
        RemoveStopWords --> Lemmatize: Extract root morphological form
    }

    NLPPreprocessing --> VectorSpaceCalculation: Clean Tokens Ready
    
    state VectorSpaceCalculation {
        [*] --> CalculateTF: Compute Term Frequency
        CalculateTF --> CalculateIDF: Compute Inverse Doc Frequency
        CalculateIDF --> ComputeCosine: Measure Cosine Angle
    }

    VectorSpaceCalculation --> HighConfidenceMatch: Cosine Score >= 0.25
    VectorSpaceCalculation --> LowConfidenceFallback: Cosine Score < 0.25
    
    HighConfidenceMatch --> PersistAndRender: Extract FAQ answer & alternatives
    LowConfidenceFallback --> PersistAndRender: Extract nearest domain suggestions
    DirectResponse --> PersistAndRender: Build intent message
    
    PersistAndRender --> Idle: Persist to MySQL & Deliver JSON to Web UI
```
