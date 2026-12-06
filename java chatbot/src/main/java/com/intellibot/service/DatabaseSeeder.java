package com.intellibot.service;

import com.intellibot.model.FAQ;
import com.intellibot.repository.FAQRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Automatically seeds comprehensive, in-depth, textbook-quality FAQ records
 * into the database upon application launch.
 */
@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private FAQRepository faqRepository;

    @Override
    public void run(String... args) {
        // Clear any old short entries so fresh in-depth answers are loaded
        faqRepository.deleteAll();

        System.out.println("🌱 Seeding IntelliBot Knowledge Base with in-depth, comprehensive technical answers...");
        List<FAQ> faqs = new ArrayList<>();

        // =========================================================================
        // 1. GREETINGS & CONVERSATIONAL INTELLIGENCE
        // =========================================================================
        faqs.add(new FAQ("Greetings", "Hello", "Hi;Hey;Good morning;Good afternoon;Greetings;Hola;Namaste",
                "Hello! Welcome to **IntelliBot**, your AI-powered computer science assistant and technical mentor.\n\n" +
                "I am equipped to provide comprehensive, in-depth explanations across major software engineering domains:\n" +
                "• **Programming Languages:** Java (Core & Advanced), Python, JavaScript\n" +
                "• **AI & Machine Learning:** Stanford CoreNLP, TF-IDF, Vector Space Model, Cosine Similarity\n" +
                "• **Databases:** MySQL, Relational DBMS, SQL, Normalization, ACID Transactions\n" +
                "• **Web Technologies:** HTML5, CSS3 Flexbox, DOM Manipulation, REST APIs\n" +
                "• **Computer Networks:** OSI 7-Layer Architecture, TCP/IP, Protocols\n\n" +
                "Feel free to ask a detailed question or click any suggested prompt to begin!",
                "hello,hi,greet,welcome,help"));

        faqs.add(new FAQ("Greetings", "Who are you?", "What is your name?;Tell me about yourself;What is IntelliBot?;Who created you?",
                "**About IntelliBot**\n\n" +
                "I am **IntelliBot**, an enterprise-grade AI chatbot developed as a final-year Bachelor of Computer Applications (**BCA**) internship project.\n\n" +
                "**System Architecture Highlights:**\n" +
                "• **Core Framework:** Java 23 & Spring Boot 3.x (Web MVC, REST API)\n" +
                "• **Linguistic NLP Engine:** Stanford CoreNLP (Sentence Splitting, Tokenization, Lemmatization, Stop-Word Elimination)\n" +
                "• **Semantic Matching Engine:** Term Frequency - Inverse Document Frequency (**TF-IDF**) vectorization coupled with **Cosine Similarity** confidence scoring\n" +
                "• **Data Persistence:** Spring Data JPA with Relational Persistence\n" +
                "• **Interactive Frontend:** Modern Deep-Navy Glassmorphism UI with Web Speech API for voice recognition and text-to-speech audio narration.",
                "who,bot,name,about,identity,creator,internship"));

        faqs.add(new FAQ("Greetings", "What topics can you help with?", "What can you do?;Show me topics;Help menu;Available categories;Capabilities",
                "**IntelliBot Knowledge Catalog**\n\n" +
                "I can provide deep, comprehensive technical answers on:\n\n" +
                "1. **Java Programming:** Object-Oriented Programming (OOP) pillars, JVM architecture, Memory management & Garbage Collection, Spring Boot, Interfaces, and Collections.\n" +
                "2. **Python Programming:** Language mechanics, List vs Tuple, List Comprehensions, Global Interpreter Lock (GIL), and Decorators.\n" +
                "3. **Artificial Intelligence:** AI classifications, Turing Test, Expert Systems, and Stanford CoreNLP pipeline.\n" +
                "4. **Machine Learning:** Supervised vs Unsupervised, Bias-Variance tradeoff, TF-IDF mathematical derivation, and Cosine Similarity vector geometry.\n" +
                "5. **DBMS & SQL:** Relational algebra, ACID properties, Normalization (1NF, 2NF, 3NF, BCNF), Primary vs Foreign Keys, and SQL vs NoSQL.\n" +
                "6. **Web Technologies:** HTML5 semantic structures, CSS3 Flexbox & Box Model, JavaScript Closures, Promises, and Event Loop.\n" +
                "7. **Computer Networks:** 7 layers of OSI model, TCP 3-way handshake vs UDP, DNS resolution, and HTTP vs HTTPS security.",
                "help,topics,menu,categories,capabilities,guide"));

        faqs.add(new FAQ("Greetings", "Goodbye", "Bye;See you later;Exit;Good night;Take care;Farewell",
                "Goodbye! Thank you for using **IntelliBot**.\n\n" +
                "Remember: Continuous learning and consistent problem-solving are the keys to mastering software engineering. Feel free to come back whenever you need technical clarification. Best of luck with your internship and studies!",
                "bye,exit,farewell,goodbye"));

        // =========================================================================
        // 2. JAVA PROGRAMMING (DEEP TECHNICAL ANSWERS)
        // =========================================================================
        faqs.add(new FAQ("Java Programming", "What is Java?", "Define Java;Explain Java programming language;What makes Java special?;Features of Java",
                "**Java Programming Language**\n\n" +
                "**Java** is a high-level, robust, class-based, object-oriented programming language originally developed by **James Gosling** at Sun Microsystems (now Oracle) in 1995.\n\n" +
                "**Core Architectural Philosophy:**\n" +
                "Java is designed around the principle of **WORA** (*\"Write Once, Run Anywhere\"*). Java source code (`.java`) is compiled by `javac` into an intermediate, platform-neutral architectural format called **Bytecode** (`.class`). This bytecode is executed by the **Java Virtual Machine (JVM)**, allowing the same compiled code to run seamlessly on Windows, Linux, or macOS.\n\n" +
                "**Key Features of Java:**\n" +
                "1. **Platform Independence:** Bytecode executes on any OS equipped with a compatible JVM.\n" +
                "2. **Object-Oriented:** Everything (except primitive types) is treated as an object, enforcing modularity and clean abstraction.\n" +
                "3. **Automatic Memory Management:** Features an automated Garbage Collector that frees developers from manual memory deallocation (`malloc`/`free`).\n" +
                "4. **Robust & Secure:** Strictly eliminates explicit pointers, enforces strong compile-time and runtime type checking, and executes within a secure JVM sandbox.\n" +
                "5. **Multithreaded:** Native built-in support for concurrent programming through threads and synchronization primitives.",
                "java,definition,wora,features,gosling,jvm,bytecode"));

        faqs.add(new FAQ("Java Programming", "What are the four pillars of OOP?", "Explain OOP concepts in Java;What is Object Oriented Programming?;Name OOP principles;Four pillars",
                "**The Four Pillars of Object-Oriented Programming (OOP)**\n\n" +
                "Object-Oriented Programming is a software paradigm centered around **data (attributes)** and **behavior (methods)** rather than procedures. Java enforces four foundational pillars:\n\n" +
                "**1. Encapsulation (Data Hiding & Protection)**\n" +
                "• **Definition:** Bundling variables and the methods that operate on them into a single class unit while restricting direct external access to internal state.\n" +
                "• **Implementation:** Declaring class attributes as `private` and exposing public `getter` and `setter` methods with validation.\n" +
                "```java\npublic class Account {\n    private double balance; // Protected\n    public double getBalance() { return balance; }\n    public void deposit(double amount) {\n        if (amount > 0) this.balance += amount;\n    }\n}\n```\n\n" +
                "**2. Inheritance (Code Reusability & Hierarchy)**\n" +
                "• **Definition:** Mechanism where a child class (subclass) inherits state and behaviors from a parent class (superclass) using the `extends` keyword.\n" +
                "• **Benefit:** Eliminates redundant code and establishes an \"IS-A\" relationship (e.g., `Dog` *IS-A* `Animal`).\n\n" +
                "**3. Polymorphism (One Interface, Multiple Forms)**\n" +
                "• **Compile-Time Polymorphism (Method Overloading):** Multiple methods in the same class sharing the same name but differing in parameter count or type.\n" +
                "• **Runtime Polymorphism (Method Overriding):** A subclass providing a specific implementation of a method already defined in its superclass using `@Override`.\n\n" +
                "**4. Abstraction (Hiding Complexity)**\n" +
                "• **Definition:** Hiding intricate internal implementation details and displaying only essential functional features to the user.\n" +
                "• **Implementation:** Achieved using `abstract` classes (0% to 100% abstraction) and `interface`s (100% pure functional contracts).",
                "oop,encapsulation,inheritance,polymorphism,abstraction,pillars,class,object"));

        faqs.add(new FAQ("Java Programming", "What is the difference between JDK, JRE, and JVM?", "Explain JVM vs JRE vs JDK;What is JDK?;What is JRE?;What is JVM?",
                "**Architectural Hierarchy: JDK vs JRE vs JVM**\n\n" +
                "Understanding the relationship between JDK, JRE, and JVM is fundamental to Java engineering:\n\n" +
                "```text\n+-------------------------------------------------------+\n| JDK (Java Development Kit)                           |\n|  +-------------------------------------------------+  |\n|  | JRE (Java Runtime Environment)                  |  |\n|  |  +---------------------------+  +-------------+ |  |\n|  |  | JVM (Java Virtual Machine)|  | Core Class  | |  |\n|  |  | (Executes Bytecode)       |  | Libraries   | |  |\n|  |  +---------------------------+  +-------------+ |  |\n|  +-------------------------------------------------+  |\n|  Development Tools: javac, jdb, jar, javadoc          |\n+-------------------------------------------------------+\n```\n\n" +
                "**1. JVM (Java Virtual Machine)**\n" +
                "• **What it is:** The abstract runtime engine that physically executes compiled Java bytecode (`.class` files).\n" +
                "• **Core Subsystems:** ClassLoader (loads classes), Bytecode Verifier (ensures security constraints), and Execution Engine (Interpreters, JIT - Just-In-Time Compiler, Garbage Collector).\n" +
                "• **Nature:** Platform-dependent (there is a unique JVM implementation for Windows, macOS, and Linux).\n\n" +
                "**2. JRE (Java Runtime Environment)**\n" +
                "• **What it is:** The software package providing the minimum environment required to *run* an already compiled Java application.\n" +
                "• **Composition:** JRE = JVM + Core Class Libraries (e.g., `java.lang`, `java.util`) + Supporting Files.\n" +
                "• **Audience:** End-users who only want to execute Java software without compiling source code.\n\n" +
                "**3. JDK (Java Development Kit)**\n" +
                "• **What it is:** The full-featured software development environment required to *develop*, compile, debug, and package Java software.\n" +
                "• **Composition:** JDK = JRE + Development Tools (`javac` compiler, `jdb` debugger, `jar` packager, `javadoc`).\n" +
                "• **Audience:** Software engineers and developers.",
                "jdk,jre,jvm,difference,architecture,compiler,bytecode"));

        faqs.add(new FAQ("Java Programming", "What is the Java Garbage Collector?", "How does garbage collection work in Java?;What is GC in Java?;Explain Java memory management",
                "**Java Garbage Collection (GC) & Memory Management**\n\n" +
                "In Java, **Garbage Collection** is an automated background process handled by the JVM that identifies and deletes unreferenced objects from the **Heap Memory**, automatically reclaiming RAM and preventing memory leaks.\n\n" +
                "**1. Heap Memory Generations:**\n" +
                "The JVM divides the Heap into distinct generational pools based on object lifetime:\n" +
                "• **Young Generation:** Where newly instantiated objects (`new`) are born. Subdivided into:\n" +
                "  - **Eden Space:** Initial allocation area.\n" +
                "  - **Survivor Spaces (S0 & S1):** Objects that survive a minor GC cycle are copied here.\n" +
                "• **Old (Tenured) Generation:** Objects that survive multiple Minor GC collection thresholds are promoted here. Holds long-lived objects.\n" +
                "• **Metaspace (Native Memory):** Stores class metadata and static variables (replaced PermGen in Java 8).\n\n" +
                "**2. How GC Works (Mark-and-Sweep Algorithm):**\n" +
                "1. **Mark Phase:** The GC traverses object reference trees starting from **GC Roots** (local variables, active threads, static references) and marks all reachable objects as alive.\n" +
                "2. **Sweep Phase:** Unmarked, unreferenced objects are purged from the heap.\n" +
                "3. **Compact Phase:** Remaining live objects are defragmented into contiguous memory blocks to accelerate subsequent allocations.\n\n" +
                "**3. Popular JVM Garbage Collectors:**\n" +
                "• **Serial GC:** Single-threaded, ideal for lightweight CLI apps.\n" +
                "• **Parallel GC:** Multi-threaded for throughput-heavy server jobs.\n" +
                "• **G1 GC (Garbage-First):** Default since Java 9; balances low latency and high throughput.\n" +
                "• **ZGC:** Ultra-low latency GC with sub-millisecond pause times.",
                "garbage,collector,gc,memory,heap,mark,sweep,young,old,generation"));

        faqs.add(new FAQ("Java Programming", "What is the difference between method overloading and overriding?", "Explain overloading vs overriding;Polymorphism in Java;Overload vs Override",
                "**Method Overloading vs Method Overriding in Java**\n\n" +
                "Both concepts implement **Polymorphism**, but they operate at fundamentally different stages of application lifecycle:\n\n" +
                "| Comparison Criterion | Method Overloading | Method Overriding |\n" +
                "| :--- | :--- | :--- |\n" +
                "| **Polymorphism Type** | **Compile-Time** (Static Binding) | **Runtime** (Dynamic Method Dispatch) |\n" +
                "| **Location** | Occurs within the **same class** | Occurs between a **superclass & subclass** |\n" +
                "| **Method Signature** | Must have **different parameters** (count or type) | Must have the **exact same signature** |\n" +
                "| **Return Type** | Can be identical or different | Must be the same (or covariant subtype) |\n" +
                "| **Private/Static Methods** | Can overload `private` & `static` methods | **Cannot** override `private` or `static` methods |\n" +
                "| **Annotation** | No annotation required | Uses `@Override` annotation for compile checks |\n\n" +
                "**Code Example:**\n" +
                "```java\n// Overloading (Compile-Time)\nclass MathUtil {\n    int add(int a, int b) { return a + b; }\n    double add(double a, double b) { return a + b; }\n}\n\n// Overriding (Runtime)\nclass Animal {\n    void sound() { System.out.println(\"Animal sound\"); }\n}\nclass Dog extends Animal {\n    @Override\n    void sound() { System.out.println(\"Dog barks\"); }\n}\n```",
                "overloading,overriding,polymorphism,compile,runtime,method"));

        faqs.add(new FAQ("Java Programming", "What is Spring Boot?", "Why use Spring Boot?;Explain Spring Boot framework;Spring Boot features;What is Spring",
                "**Spring Boot Framework**\n\n" +
                "**Spring Boot** is an open-source, production-ready extension of the enterprise Spring Framework developed by Pivotal/VMware. It is designed to radically simplify the creation of stand-alone, production-grade Spring applications with **minimal boilerplate configuration**.\n\n" +
                "**Core Architectural Pillars:**\n" +
                "1. **Embedded Web Servers:** Eliminates the need to install and deploy WAR files to external web servers. Ships with embedded **Tomcat**, Jetty, or Undertow.\n" +
                "2. **Starter Dependencies (`pom.xml`):** Consolidates complex dependency trees into single \"starter\" packages (e.g., `spring-boot-starter-web` pulls in Tomcat, Jackson JSON, and Spring MVC automatically).\n" +
                "3. **Auto-Configuration (`@EnableAutoConfiguration`):** Spring Boot inspects libraries present on the classpath and automatically configures beans (e.g., detecting `mysql-connector-j` automatically configures a DataSource).\n" +
                "4. **Actuator:** Provides built-in production metrics, application health status, and environment audits via REST endpoints.\n" +
                "5. **Microservices Ready:** Industry standard framework for building lightweight, scalable REST APIs and cloud-native microservices.",
                "spring,boot,framework,microservices,tomcat,starter,autoconfiguration"));

        faqs.add(new FAQ("Java Programming", "What is the difference between an Interface and an Abstract Class?", "Interface vs Abstract class;When to use interface;Abstract class in Java",
                "**Interface vs Abstract Class in Java**\n\n" +
                "Both abstract classes and interfaces are used to achieve **Abstraction**, but serve distinct design purposes:\n\n" +
                "| Feature | Interface | Abstract Class |\n" +
                "| :--- | :--- | :--- |\n" +
                "| **Multiple Inheritance** | A class can implement **multiple** interfaces | A class can extend only **one** class |\n" +
                "| **Field Types** | Variables are implicitly `public static final` (constants) | Can possess non-static, non-final instance fields |\n" +
                "| **Method Implementation** | Historically only abstract methods; Java 8+ allows `default` and `static` methods | Can have fully implemented concrete methods alongside abstract methods |\n" +
                "| **Constructor** | **Cannot** have constructors | Can have constructors invoked via `super()` |\n" +
                "| **Design Purpose** | Defines a behavioral contract (*\"CAN-DO\"* relationship) | Defines a shared base identity (*\"IS-A\"* relationship) |\n" +
                "| **Speed** | Slightly slower due to dynamic lookup | Faster execution |\n\n" +
                "**Design Guideline:**\n" +
                "Use an **Interface** when unrelated classes must adhere to a standard API contract. Use an **Abstract Class** when related classes share common state, internal fields, and core method implementations.",
                "interface,abstract,contracts,inheritance,design"));

        // =========================================================================
        // 3. PYTHON PROGRAMMING
        // =========================================================================
        faqs.add(new FAQ("Python Programming", "What is Python?", "Define Python language;Why is Python popular?;Features of Python",
                "**Python Programming Language**\n\n" +
                "**Python** is an interpreted, high-level, dynamically typed, multi-paradigm programming language created by **Guido van Rossum** and first released in 1991.\n\n" +
                "**Core Characteristics:**\n" +
                "1. **Readability & Clean Syntax:** Enforces clean code formatting using significant whitespace (indentation) rather than curly braces `{}`.\n" +
                "2. **Interpreted Execution:** Source code is converted to bytecode and interpreted line-by-line by the CPython Virtual Machine, accelerating rapid prototyping.\n" +
                "3. **Dynamic Typing:** Variable types are resolved at runtime without explicit declarations (`x = 10` automatically infers an integer).\n" +
                "4. **Extensive Standard Library (\"Batteries Included\"):** Features massive built-in module support for file I/O, networking, regular expressions, and mathematics.\n" +
                "5. **Domain Dominance:** De-facto standard language for Artificial Intelligence, Machine Learning (TensorFlow, PyTorch), Data Science (Pandas, NumPy), and backend web APIs (Django, FastAPI).",
                "python,definition,interpreted,syntax,guido,data,science"));

        faqs.add(new FAQ("Python Programming", "What is the difference between a list and a tuple in Python?", "List vs tuple;Are tuples mutable in Python?;Difference between list and tuple",
                "**Python: List vs Tuple**\n\n" +
                "Both are ordered sequence data structures in Python, but they differ fundamentally in mutability, memory usage, and performance:\n\n" +
                "| Feature | List | Tuple |\n" +
                "| :--- | :--- | :--- |\n" +
                "| **Mutability** | **Mutable** (Elements can be modified, added, or deleted) | **Immutable** (Cannot be altered once created) |\n" +
                "| **Syntax** | Square brackets: `my_list = [1, 2, 3]` | Parentheses: `my_tuple = (1, 2, 3)` |\n" +
                "| **Memory Efficiency** | Consumes more memory due to dynamic over-allocation | Memory efficient; exact byte allocation |\n" +
                "| **Performance** | Slower iteration and index lookup | Faster execution; optimized by Python compiler |\n" +
                "| **Dictionary Keys** | Cannot be used as dictionary keys (unhashable) | **Can** be used as dictionary keys if elements are immutable |\n" +
                "| **Use Case** | Collections of data that change dynamically | Fixed reference data, coordinates, database records |",
                "list,tuple,mutable,immutable,python,memory,hashing"));

        faqs.add(new FAQ("Python Programming", "What is a list comprehension in Python?", "How do list comprehensions work?;Syntax of list comprehension;Explain list comprehension",
                "**Python List Comprehensions**\n\n" +
                "A **List Comprehension** provides an elegant, concise syntax to construct a new list based on an existing iterable (such as a list, range, or tuple) in a single readable line.\n\n" +
                "**Standard Syntax:**\n" +
                "```python\nnew_list = [expression for item in iterable if condition]\n```\n\n" +
                "**Comparison: Traditional Loop vs List Comprehension**\n" +
                "```python\n# 1. Traditional Loop (4 lines)\neven_squares = []\nfor x in range(10):\n    if x % 2 == 0:\n        even_squares.append(x ** 2)\n\n# 2. List Comprehension (1 line, faster bytecode execution)\neven_squares = [x ** 2 for x in range(10) if x % 2 == 0]\n# Result: [0, 4, 16, 36, 64]\n```\n\n" +
                "**Advantages:**\n" +
                "• **Performance:** Executes at C-language speed within CPython bytecode, avoiding overhead of repetitive `.append()` lookups.\n" +
                "• **Conciseness:** Replaces multi-line accumulation loops with clear declarative intent.",
                "comprehension,list,syntax,python,loop,functional"));

        faqs.add(new FAQ("Python Programming", "What is the Python GIL?", "Explain Global Interpreter Lock;What is GIL in Python?;GIL explained",
                "**The Python Global Interpreter Lock (GIL)**\n\n" +
                "The **Global Interpreter Lock (GIL)** is a mutual-exclusion lock (mutex) used by the standard **CPython** implementation to ensure that only **one native thread executes Python bytecode at a single time**, even on multi-core processor architectures.\n\n" +
                "**Why Does the GIL Exist?**\n" +
                "CPython's internal memory management relies heavily on **reference counting**. Without the GIL, concurrent threads could simultaneously increment or decrement object reference counters, resulting in race conditions and catastrophic memory leaks.\n\n" +
                "**Practical Impact:**\n" +
                "• **CPU-Bound Tasks (Heavy computation/math):** Multi-threading in Python will *not* leverage multiple CPU cores due to GIL serialization.\n" +
                "• **I/O-Bound Tasks (Web scraping, database queries, file downloads):** Multi-threading works efficiently because threads release the GIL while awaiting I/O responses.\n\n" +
                "**Solutions for Multi-Core CPU Parallelism:**\n" +
                "1. Use the `multiprocessing` module (spawns separate OS processes, each with its own GIL and memory space).\n" +
                "2. Use alternate Python implementations without a GIL (e.g., PyPy STM, Jython).\n" +
                "3. Delegate heavy computational tasks to optimized C-extensions (such as NumPy).",
                "gil,lock,threads,multithreading,cpython,mutex,parallelism"));

        // =========================================================================
        // 4. ARTIFICIAL INTELLIGENCE & NLP
        // =========================================================================
        faqs.add(new FAQ("Artificial Intelligence", "What is Artificial Intelligence?", "Define AI;What is AI in computer science?;Explain Artificial Intelligence",
                "**Artificial Intelligence (AI)**\n\n" +
                "**Artificial Intelligence (AI)** is a premier branch of computer science dedicated to engineering machines and computational systems capable of performing tasks that historically required human cognitive intelligence.\n\n" +
                "**Three Tiers of AI:**\n" +
                "1. **Artificial Narrow Intelligence (ANI / Weak AI):** AI specialized to excel at a single dedicated task (e.g., IntelliBot chatbot, chess engines, spam filters, face recognition). All current real-world AI is ANI.\n" +
                "2. **Artificial General Intelligence (AGI / Strong AI):** Theoretical AI that possesses human-level cognitive flexibility across all intellectual domains.\n" +
                "3. **Artificial Superintelligence (ASI):** Hypothetical AI that surpasses human intellectual capability across creativity, scientific synthesis, and general wisdom.\n\n" +
                "**Major Disciplines of AI:**\n" +
                "• **Natural Language Processing (NLP):** Understanding and generating human language.\n" +
                "• **Machine Learning (ML):** Algorithmic systems that learn from empirical data.\n" +
                "• **Computer Vision:** Image identification, scene parsing, and object detection.\n" +
                "• **Robotics:** Intelligent control of physical actuators and spatial navigation.",
                "ai,artificial,intelligence,turing,ani,agi,nlp"));

        faqs.add(new FAQ("Artificial Intelligence", "What is Natural Language Processing (NLP)?", "Define NLP;Explain Natural Language Processing;How does NLP work?",
                "**Natural Language Processing (NLP)**\n\n" +
                "**Natural Language Processing (NLP)** is a multidisciplinary domain bridging computer science, artificial intelligence, and computational linguistics that empowers computers to analyze, comprehend, and synthesize human natural languages.\n\n" +
                "**Standard NLP Computational Pipeline:**\n" +
                "1. **Sentence Boundary Detection (Sentence Splitting):** Dividing continuous raw text into distinct grammatical sentences.\n" +
                "2. **Tokenization:** Breaking sentences down into individual word units called *tokens*.\n" +
                "3. **Normalization:** Stripping punctuation, formatting characters, and converting text to uniform casing.\n" +
                "4. **Stop-Word Removal:** Eliminating high-frequency, non-content grammatical words (e.g., 'the', 'is', 'at').\n" +
                "5. **Stemming & Lemmatization:** Reducing inflected word forms to their canonical root forms (e.g., 'running' -> 'run').\n" +
                "6. **Part-of-Speech (POS) Tagging:** Assigning grammatical classifications (Noun, Verb, Adjective) to each token.\n" +
                "7. **Semantic Analysis & Vectorization:** Converting text into mathematical vectors (such as TF-IDF or Word Embeddings) for semantic comparison.",
                "nlp,natural,language,processing,pipeline,tokenization,lemmatization"));

        faqs.add(new FAQ("Artificial Intelligence", "What is Stanford CoreNLP?", "Why use Stanford CoreNLP?;What does CoreNLP do?;CoreNLP architecture",
                "**Stanford CoreNLP Toolkit**\n\n" +
                "**Stanford CoreNLP** is an enterprise-grade computational linguistics toolkit authored by the **Stanford Natural Language Processing Group** at Stanford University. It is engineered in pure Java and provides a pipeline architecture for processing linguistic data.\n\n" +
                "**Key Pipeline Annotators:**\n" +
                "• `tokenize`: Splits raw character streams into discrete linguistic tokens.\n" +
                "• `ssplit`: Segments token streams into syntactic sentences.\n" +
                "• `pos`: Part-of-speech tagger labeling words as nouns, verbs, etc.\n" +
                "• `lemma`: Lemmatizes tokens to canonical dictionary headwords.\n" +
                "• `ner`: Named Entity Recognizer detecting people, organizations, dates, and locations.\n" +
                "• `parse`: Produces full syntactic constituent and dependency parse trees.\n\n" +
                "**Role in IntelliBot:**\n" +
                "In our IntelliBot internship architecture, Stanford CoreNLP provides the **Text Preprocessing Pipeline**, ensuring incoming user messages are stripped of noise and converted into canonical lemmas before passing into our TF-IDF Cosine Similarity engine.",
                "stanford,corenlp,nlp,java,annotators,pipeline,stanfordnlp"));

        // =========================================================================
        // 5. MACHINE LEARNING & MATHEMATICAL RETRIEVAL
        // =========================================================================
        faqs.add(new FAQ("Machine Learning", "What is Machine Learning?", "Define Machine Learning;Explain ML;Types of machine learning",
                "**Machine Learning (ML)**\n\n" +
                "**Machine Learning** is a prominent subset of Artificial Intelligence centered on developing mathematical algorithms that automatically improve their performance on a specific task through empirical experience and exposure to data, without being explicitly programmed.\n\n" +
                "**The Three Major Paradigms of Machine Learning:**\n\n" +
                "1. **Supervised Learning:**\n" +
                "• Model is trained on **labeled input-output pairs** $(X, Y)$.\n" +
                "• **Sub-tasks:** Classification (predicting discrete classes, e.g., Spam vs Not Spam) and Regression (predicting continuous real values, e.g., Housing Prices).\n" +
                "• **Common Algorithms:** Linear Regression, Logistic Regression, Support Vector Machines (SVM), Random Forests.\n\n" +
                "2. **Unsupervised Learning:**\n" +
                "• Model discovers hidden patterns, clusters, or intrinsic representations within **unlabeled data** $(X)$.\n" +
                "• **Sub-tasks:** Clustering (e.g., K-Means, DBSCAN) and Dimensionality Reduction (e.g., Principal Component Analysis - PCA).\n\n" +
                "3. **Reinforcement Learning:**\n" +
                "• An autonomous agent learns to navigate an environment through trial-and-error, maximizing cumulative **rewards** and minimizing penalties (e.g., AlphaGo, self-driving vehicle pathfinding).",
                "ml,machine,learning,supervised,unsupervised,reinforcement"));

        faqs.add(new FAQ("Machine Learning", "What is TF-IDF?", "Explain TF-IDF;What does TF-IDF stand for?;How is TF-IDF calculated?;TF-IDF formula",
                "**TF-IDF: Term Frequency – Inverse Document Frequency**\n\n" +
                "**TF-IDF** is a foundational numerical statistic from Information Retrieval that quantifies how important a word is to a specific document within a collection or corpus.\n\n" +
                "**1. Term Frequency (TF):**\n" +
                "Measures the density or frequency of a term $t$ in document $d$:\n" +
                "$$\\text{TF}(t, d) = \\frac{\\text{Number of times term } t \\text{ appears in document } d}{\\text{Total number of terms in document } d}$$\n\n" +
                "**2. Inverse Document Frequency (IDF):**\n" +
                "Measures how informative or rare a term is across all $N$ documents in the corpus $D$. Rare words receive higher weights, while ubiquitous words receive lower weights:\n" +
                "$$\\text{IDF}(t, D) = 1 + \\ln\\left(\\frac{|D| + 1}{\\text{DF}(t) + 1}\\right)$$\n" +
                "*(where $\\text{DF}(t)$ is the document frequency, or number of documents containing term $t$)*.\n\n" +
                "**3. Combined TF-IDF Weight:**\n" +
                "$$\\text{TF-IDF}(t, d, D) = \\text{TF}(t, d) \\times \\text{IDF}(t, D)$$\n\n" +
                "**Usage in IntelliBot:**\n" +
                "Every FAQ question and the user's incoming query are converted into multi-dimensional TF-IDF vectors, allowing our system to mathematically calculate question similarity.",
                "tfidf,term,frequency,inverse,formula,mathematics,retrieval"));

        faqs.add(new FAQ("Machine Learning", "What is Cosine Similarity?", "Explain Cosine Similarity in NLP;Formula for Cosine Similarity;How does Cosine Similarity work?",
                "**Cosine Similarity in Vector Space Retrieval**\n\n" +
                "**Cosine Similarity** is a metric that measures the semantic similarity between two non-zero vectors in an $n$-dimensional inner product space by evaluating the **cosine of the angle** between them.\n\n" +
                "**Mathematical Formulation:**\n" +
                "Given user query vector $\\vec{u}$ and candidate FAQ vector $\\vec{v}$:\n" +
                "$$\\text{Cosine Similarity}(\\vec{u}, \\vec{v}) = \\frac{\\vec{u} \\cdot \\vec{v}}{\\|\\vec{u}\\| \\|\\vec{v}\\|} = \\frac{\\sum_{i=1}^n u_i v_i}{\\sqrt{\\sum_{i=1}^n u_i^2} \\times \\sqrt{\\sum_{i=1}^n v_i^2}}$$\n\n" +
                "**Interpretation of Values:**\n" +
                "• **1.0 (100% Match):** Vectors point in the exact same orientation (identical semantic content).\n" +
                "• **0.0 (0% Match):** Vectors are orthogonal (90-degree angle; share zero common terms).\n\n" +
                "**Why Cosine Similarity Beats Euclidean Distance for Text:**\n" +
                "Euclidean distance measures the physical distance between points, so short questions and long answers would yield high distance simply due to document length. Cosine Similarity measures **directional angle**, making it completely invariant to document length!",
                "cosine,similarity,vector,dot,angle,formula,retrieval,math"));

        // =========================================================================
        // 6. DATABASE MANAGEMENT SYSTEMS (DBMS)
        // =========================================================================
        faqs.add(new FAQ("Database Management Systems", "What are ACID properties in DBMS?", "Explain ACID properties;What does ACID stand for?;ACID in database",
                "**ACID Properties in Relational DBMS**\n\n" +
                "In Database Management Systems, an **ACID transaction** guarantees that a series of database operations execute reliably, maintaining absolute integrity even during power outages, crashes, or concurrency conflicts:\n\n" +
                "**1. Atomicity (\"All or Nothing\")**\n" +
                "• Every statement in a transaction constitutes a single indivisible unit.\n" +
                "• Either all operations commit successfully, or the entire transaction is rolled back (`ROLLBACK`) to its initial state if any error occurs.\n" +
                "• *Example:* In a bank transfer, deducting ₹500 from Account A and crediting ₹500 to Account B must both succeed, or neither happens.\n\n" +
                "**2. Consistency (\"Preserves Rules\")**\n" +
                "• A transaction must transition the database from one valid state to another valid state, respecting all constraints (Foreign Keys, Unique constraints, Check conditions).\n\n" +
                "**3. Isolation (\"Concurrent Independence\")**\n" +
                "• Simultaneously executing transactions operate independently without seeing each other's intermediate uncommitted states, preventing Dirty Reads, Non-repeatable Reads, and Phantom Reads.\n\n" +
                "**4. Durability (\"Permanent Persistence\")**\n" +
                "• Once a transaction commits (`COMMIT`), its updates persist permanently in non-volatile storage (via write-ahead transaction logs) and cannot be lost even in a system crash.",
                "acid,atomicity,consistency,isolation,durability,transactions,dbms"));

        faqs.add(new FAQ("Database Management Systems", "What is Database Normalization?", "Explain 1NF 2NF 3NF;Why normalize databases?;Normalization in DBMS;BCNF",
                "**Database Normalization**\n\n" +
                "**Normalization** is a formal, systematic database design technique that organizes relational tables to minimize data redundancy and eliminate **data modification anomalies** (Insertion, Update, and Deletion anomalies).\n\n" +
                "**Normal Forms Hierarchy:**\n\n" +
                "**1. First Normal Form (1NF)**\n" +
                "• Each column must contain atomic (indivisible) values.\n" +
                "• No repeating groups or arrays allowed.\n" +
                "• Each row must be uniquely identifiable via a Primary Key.\n\n" +
                "**2. Second Normal Form (2NF)**\n" +
                "• Table must already satisfy **1NF**.\n" +
                "• Must eliminate all **Partial Functional Dependencies** (every non-key attribute must depend fully on the complete primary key, not just a part of a composite key).\n\n" +
                "**3. Third Normal Form (3NF)**\n" +
                "• Table must already satisfy **2NF**.\n" +
                "• Must eliminate all **Transitive Dependencies** (non-key attributes must not depend on other non-key attributes: A -> B -> C).\n\n" +
                "**4. Boyce-Codd Normal Form (BCNF)**\n" +
                "• A stricter variant of 3NF where for every functional dependency X -> Y, the determinant X must strictly be a Super Key.",
                "normalization,1nf,2nf,3nf,bcnf,redundancy,anomalies,dbms"));

        faqs.add(new FAQ("Database Management Systems", "What is the difference between SQL and NoSQL?", "SQL vs NoSQL;Relational vs non-relational database;When to use NoSQL",
                "**SQL (Relational) vs NoSQL (Non-Relational) Databases**\n\n" +
                "| Feature | SQL Databases (e.g., MySQL, PostgreSQL) | NoSQL Databases (e.g., MongoDB, Cassandra) |\n" +
                "| :--- | :--- | :--- |\n" +
                "| **Data Model** | Relational, structured tables with strict columns & rows | Document (JSON), Key-Value, Columnar, or Graph-based |\n" +
                "| **Schema** | **Predefined / Strict Schema** (requires migration for updates) | **Dynamic / Flexible Schema** (unstructured data) |\n" +
                "| **Scaling** | **Vertically Scalable** (upgrade CPU, RAM, SSD on one server) | **Horizontally Scalable** (distribute shards across many nodes) |\n" +
                "| **Transactions** | Strict **ACID** guarantees (high consistency) | Emphasizes **BASE** properties (Basically Available, Soft state, Eventual consistency) |\n" +
                "| **Query Language** | Structured Query Language (SQL) with complex `JOIN`s | Object-oriented APIs, JSON query syntax, key lookups |\n" +
                "| **Best Suited For** | Financial systems, ERP, CRM, relational analytics | Big Data, real-time analytics, IoT streaming, social media feeds |",
                "sql,nosql,relational,mongodb,mysql,acid,scaling"));

        // =========================================================================
        // 7. WEB TECHNOLOGIES: HTML, CSS & JAVASCRIPT
        // =========================================================================
        faqs.add(new FAQ("HTML and CSS", "What is CSS Flexbox?", "Explain Flexbox in CSS;How does flexbox work?;Flexbox properties",
                "**CSS Flexible Box Layout (Flexbox)**\n\n" +
                "**Flexbox** is a modern one-dimensional layout model in CSS designed to distribute space dynamically and align elements along a single axis (row or column), even when element dimensions are unknown or dynamic.\n\n" +
                "**The Two Coordinate Axes:**\n" +
                "• **Main Axis:** Primary direction defined by `flex-direction` (`row` or `column`).\n" +
                "• **Cross Axis:** Perpendicular to the main axis.\n\n" +
                "**Essential Parent (Container) Properties:**\n" +
                "• `display: flex;`: Initiates the flex formatting context.\n" +
                "• `flex-direction: row | column;`: Orients the main axis.\n" +
                "• `justify-content`: Aligns items along the **Main Axis** (`flex-start`, `center`, `flex-end`, `space-between`, `space-around`).\n" +
                "• `align-items`: Aligns items across the **Cross Axis** (`stretch`, `center`, `flex-start`, `flex-end`).\n" +
                "• `flex-wrap: wrap;`: Allows flex items to break onto multiple lines.\n\n" +
                "**Essential Child (Item) Properties:**\n" +
                "• `flex-grow`: Ratio indicating how much remaining container space the child should claim.\n" +
                "• `flex-shrink`: Ability of item to shrink if container space contracts.\n" +
                "• `align-self`: Overrides parent's `align-items` for a specific child.",
                "css,flexbox,layout,align,axis,responsive,html"));

        faqs.add(new FAQ("JavaScript", "What is a Closure in JavaScript?", "Explain JS closures;How do closures work?;Closure definition",
                "**JavaScript Closures Explained**\n\n" +
                "A **Closure** is a fundamental JavaScript mechanism wherein an inner function retains access to variables from its outer (enclosing) function's **lexical scope**, even after the outer function has finished executing and returned.\n\n" +
                "**Code Demonstration:**\n" +
                "```javascript\nfunction createCounter() {\n    let count = 0; // Private variable encapsulated in lexical scope\n    return {\n        increment: function() {\n            count++;\n            return count;\n        },\n        getCount: function() { return count; }\n    };\n}\n\nconst counter = createCounter();\nconsole.log(counter.increment()); // 1\nconsole.log(counter.increment()); // 2\nconsole.log(counter.count);       // undefined (Protected from outside tampering!)\n```\n\n" +
                "**Primary Practical Use Cases:**\n" +
                "1. **Data Encapsulation & Private State:** Emulating private variables before modern class `#private` fields existed.\n" +
                "2. **Function Factories:** Creating specialized utility functions from general templates.\n" +
                "3. **Asynchronous Callbacks:** Preserving context in event listeners and timers.",
                "closure,scope,lexical,javascript,functions,encapsulation"));

        faqs.add(new FAQ("JavaScript", "What is a Promise in JavaScript?", "Explain JavaScript Promises;What is async await?;Promises in JS",
                "**JavaScript Promises & Async/Await**\n\n" +
                "A **Promise** is a modern JavaScript object representing the eventual completion (or failure) of an asynchronous operation and its resulting value, eliminating the infamous \"Callback Hell\".\n\n" +
                "**The Three States of a Promise:**\n" +
                "1. **Pending:** Initial state; neither fulfilled nor rejected.\n" +
                "2. **Fulfilled:** The asynchronous task succeeded, calling `resolve(value)`.\n" +
                "3. **Rejected:** The asynchronous task failed, calling `reject(error)`.\n\n" +
                "**Promise Syntax (`.then()` / `.catch()`):**\n" +
                "```javascript\nfetch('https://api.example.com/data')\n    .then(response => response.json())\n    .then(data => console.log(data))\n    .catch(error => console.error('Fetch error:', error));\n```\n\n" +
                "**Modern `async` / `await` Syntax:**\n" +
                "Introduced in ES2017, `async/await` is syntactic sugar over Promises, allowing asynchronous code to read like clean, synchronous procedural logic:\n" +
                "```javascript\nasync function loadData() {\n    try {\n        const response = await fetch('/api/chat/message');\n        const data = await response.json();\n        console.log(data);\n    } catch (err) {\n        console.error(err);\n    }\n}\n```",
                "promise,async,await,asynchronous,javascript,fetch"));

        // =========================================================================
        // 8. COMPUTER NETWORKS
        // =========================================================================
        faqs.add(new FAQ("Computer Networks", "What is the OSI Model?", "Explain 7 layers of OSI model;What is OSI model?;OSI layers explained",
                "**The 7 Layers of the OSI Model**\n\n" +
                "The **Open Systems Interconnection (OSI)** model is a theoretical architectural framework established by the ISO that standardizes communication functions across telecommunication systems into 7 distinct layers:\n\n" +
                "1. **Layer 7 - Application Layer:** Direct interface with user applications (Protocols: HTTP, HTTPS, FTP, SMTP, DNS).\n" +
                "2. **Layer 6 - Presentation Layer:** Formats, compresses, and encrypts/decrypts data (e.g., SSL/TLS, JPEG, ASCII).\n" +
                "3. **Layer 5 - Session Layer:** Establishes, manages, and terminates conversational sessions between endpoints (e.g., NetBIOS, RPC).\n" +
                "4. **Layer 4 - Transport Layer:** End-to-end reliability, flow control, segmentation, and error checking (Protocols: TCP, UDP; Data unit: **Segments**).\n" +
                "5. **Layer 3 - Network Layer:** Logical addressing and routing of packets across disparate network topologies (Protocols: IPv4, IPv6, ICMP; Data unit: **Packets**).\n" +
                "6. **Layer 2 - Data Link Layer:** Physical node-to-node hop delivery, MAC addressing, frame framing, and error detection (Protocols: Ethernet, Wi-Fi 802.11; Data unit: **Frames**).\n" +
                "7. **Layer 1 - Physical Layer:** Electrical, optical, or radio transmission of raw unstructured binary bitstreams over physical mediums (Cables, Fiber optics, Radio frequencies; Data unit: **Bits**).",
                "osi,model,layers,network,tcp,application,transport"));

        faqs.add(new FAQ("Computer Networks", "What is the difference between TCP and UDP?", "TCP vs UDP;Transmission Control Protocol vs User Datagram Protocol;Difference between TCP and UDP",
                "**TCP (Transmission Control Protocol) vs UDP (User Datagram Protocol)**\n\n" +
                "Both are primary **Transport Layer (Layer 4)** protocols, but they serve drastically different transmission needs:\n\n" +
                "| Comparison Metric | TCP | UDP |\n" +
                "| :--- | :--- | :--- |\n" +
                "| **Connection Type** | **Connection-Oriented** (Requires 3-Way Handshake) | **Connectionless** (Sends packets without pre-negotiation) |\n" +
                "| **Reliability** | **Guaranteed delivery** with acknowledgments (`ACK`) & retransmissions | **Unreliable** (\"Best-effort\" delivery; packets may drop) |\n" +
                "| **Ordering** | Guarantees packets arrive in exact sequential order | Packets may arrive out of order or duplicate |\n" +
                "| **Header Overhead** | Heavy (20 to 60 bytes header) | Lightweight (Fixed 8 bytes header) |\n" +
                "| **Speed** | Slower due to handshakes, flow control & congestion control | **Extremely fast** with minimal latency |\n" +
                "| **Use Cases** | Web pages (HTTP/HTTPS), Email (SMTP), File transfer (FTP) | Video streaming, Online gaming, VoIP, DNS queries |",
                "tcp,udp,protocol,transport,handshake,networking"));

        faqRepository.saveAll(faqs);
        System.out.println("✅ Successfully populated database with " + faqs.size() + " in-depth, comprehensive technical FAQs!");
    }
}
