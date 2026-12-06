/**
 * IntelliBot - Frontend Client Controller
 * Multi-Domain Specialization Rooms & Category-Filtered History Management
 * Final-Year BCA Internship Project
 */

document.addEventListener('DOMContentLoaded', () => {
    // Session Identification
    let sessionId = localStorage.getItem('intellibot_session_id');
    if (!sessionId) {
        sessionId = 'sess_' + Math.random().toString(36).substring(2, 11) + '_' + Date.now();
        localStorage.setItem('intellibot_session_id', sessionId);
    }

    // Current Active Specialization Room (default: Java Programming)
    let currentCategory = localStorage.getItem('intellibot_active_room') || 'Java Programming';

    // TTS Voice Setting
    let isTtsEnabled = false;

    // Room Configurations Dictionary
    const ROOM_CONFIG = {
        "Java Programming": {
            badge: "Java Specialization",
            title: "IntelliBot • Java Expert Room",
            subtitle: "Dedicated assistant for Java programming, JVM, Spring Boot & OOP",
            icon: "fa-brands fa-java",
            placeholder: "Ask any Java question... (e.g. What are the four pillars of OOP?)",
            welcomeTitle: "Welcome to the Java Room!",
            welcomeDesc: "This room is trained to answer specifically for Java: OOP pillars, JVM architecture, Memory Management & GC, Spring Boot, and Collections.",
            prompts: [
                "What are the four pillars of OOP?",
                "Difference between JDK, JRE, and JVM",
                "How does Java Garbage Collection work?"
            ]
        },
        "Python Programming": {
            badge: "Python Specialization",
            title: "IntelliBot • Python Expert Room",
            subtitle: "Dedicated assistant for Python language, CPython, GIL & data structures",
            icon: "fa-brands fa-python",
            placeholder: "Ask any Python question... (e.g. What is list comprehension?)",
            welcomeTitle: "Welcome to the Python Room!",
            welcomeDesc: "Specialized in Python programming: List vs Tuple, List Comprehensions, Global Interpreter Lock (GIL), Decorators, and CPython internals.",
            prompts: [
                "What is a list comprehension in Python?",
                "Difference between a list and a tuple in Python",
                "Explain the Python Global Interpreter Lock (GIL)"
            ]
        },
        "Artificial Intelligence": {
            badge: "AI & NLP Specialization",
            title: "IntelliBot • AI & NLP Room",
            subtitle: "Dedicated assistant for NLP, Turing Tests, Expert Systems & CoreNLP",
            icon: "fa-solid fa-microchip",
            placeholder: "Ask any AI/NLP question... (e.g. What is Stanford CoreNLP?)",
            welcomeTitle: "Welcome to the AI & NLP Room!",
            welcomeDesc: "Focused on Artificial Intelligence and NLP: Computational linguistics, Stanford CoreNLP pipeline, Lemmatization, and Turing Tests.",
            prompts: [
                "What is Stanford CoreNLP?",
                "Explain Natural Language Processing pipeline",
                "What is Artificial Intelligence?"
            ]
        },
        "Machine Learning": {
            badge: "ML Specialization",
            title: "IntelliBot • Machine Learning Room",
            subtitle: "Dedicated assistant for TF-IDF, Cosine Similarity & ML paradigms",
            icon: "fa-solid fa-chart-line",
            placeholder: "Ask any ML question... (e.g. Explain TF-IDF and Cosine Similarity)",
            welcomeTitle: "Welcome to the Machine Learning Room!",
            welcomeDesc: "Focused on mathematical machine learning: Supervised vs Unsupervised, Bias-Variance tradeoff, TF-IDF formulas, and Cosine vector similarity.",
            prompts: [
                "Explain TF-IDF and Cosine Similarity",
                "Supervised vs Unsupervised Learning",
                "What is Overfitting in Machine Learning?"
            ]
        },
        "Database Management Systems": {
            badge: "DBMS & SQL Specialization",
            title: "IntelliBot • DBMS & SQL Room",
            subtitle: "Dedicated assistant for Relational databases, ACID, Normalization & SQL",
            icon: "fa-solid fa-database",
            placeholder: "Ask any DBMS question... (e.g. What are ACID properties?)",
            welcomeTitle: "Welcome to the DBMS & SQL Room!",
            welcomeDesc: "Trained in relational database theory: ACID transaction guarantees, Normalization (1NF, 2NF, 3NF, BCNF), and SQL vs NoSQL comparisons.",
            prompts: [
                "What are ACID properties in DBMS?",
                "Explain Database Normalization (1NF to 3NF)",
                "Difference between SQL and NoSQL"
            ]
        },
        "Computer Networks": {
            badge: "Networks Specialization",
            title: "IntelliBot • Computer Networks Room",
            subtitle: "Dedicated assistant for OSI 7-Layer model, TCP/IP & Protocols",
            icon: "fa-solid fa-network-wired",
            placeholder: "Ask any networking question... (e.g. Explain OSI model layers)",
            welcomeTitle: "Welcome to the Computer Networks Room!",
            welcomeDesc: "Specialized in telecommunication and network protocols: 7-layer OSI model, TCP 3-way handshake vs UDP, and IP addressing.",
            prompts: [
                "Explain the 7 layers of the OSI model",
                "Difference between TCP and UDP",
                "What is the difference between HTTP and HTTPS?"
            ]
        },
        "JavaScript": {
            badge: "JavaScript Specialization",
            title: "IntelliBot • JavaScript Room",
            subtitle: "Dedicated assistant for JS Closures, Promises, Async/Await & Event Loop",
            icon: "fa-brands fa-js",
            placeholder: "Ask any JavaScript question... (e.g. What is a closure?)",
            welcomeTitle: "Welcome to the JavaScript Room!",
            welcomeDesc: "Specialized in modern ECMAScript: Closures, Lexical scoping, Promises, Async/Await, and DOM manipulation.",
            prompts: [
                "What is a Closure in JavaScript?",
                "Explain JavaScript Promises and async/await",
                "Difference between var, let, and const"
            ]
        },
        "HTML and CSS": {
            badge: "HTML & CSS Specialization",
            title: "IntelliBot • HTML5 & CSS3 Room",
            subtitle: "Dedicated assistant for Flexbox, CSS Box Model & Responsive Design",
            icon: "fa-brands fa-css3-alt",
            placeholder: "Ask any HTML/CSS question... (e.g. What is CSS Flexbox?)",
            welcomeTitle: "Welcome to the HTML & CSS Room!",
            welcomeDesc: "Specialized in web presentation standards: Semantic HTML5, CSS3 Flexible Box Layout (Flexbox), Box Model, and Media Queries.",
            prompts: [
                "What is CSS Flexbox and how does it work?",
                "Explain the CSS Box Model",
                "What are CSS Media Queries?"
            ]
        },
        "ALL": {
            badge: "General Multi-Domain",
            title: "IntelliBot • General Technical Room",
            subtitle: "Unified assistant across all 10 computer science disciplines",
            icon: "fa-solid fa-globe",
            placeholder: "Ask any technical question across all domains...",
            welcomeTitle: "Welcome to IntelliBot Global!",
            welcomeDesc: "Unified access across Java, Python, AI, ML, DBMS, Networks, HTML, CSS, and JavaScript.",
            prompts: [
                "What are the four pillars of OOP?",
                "Explain TF-IDF and Cosine Similarity",
                "What are ACID properties in DBMS?"
            ]
        }
    };

    // DOM Elements
    const chatForm = document.getElementById('chatForm');
    const userInput = document.getElementById('userInput');
    const sendBtn = document.getElementById('sendBtn');
    const voiceBtn = document.getElementById('voiceBtn');
    const messagesContainer = document.getElementById('messagesContainer');
    const typingIndicator = document.getElementById('typingIndicator');
    const suggestionsBar = document.getElementById('suggestionsBar');
    const clearChatBtn = document.getElementById('clearChatBtn');
    const ttsToggleBtn = document.getElementById('ttsToggleBtn');
    const stopTtsBtn = document.getElementById('stopTtsBtn');

    // Room Header Elements
    const roomBadge = document.getElementById('roomBadge');
    const roomSubtitle = document.getElementById('roomSubtitle');
    const headerIcon = document.getElementById('headerIcon');
    const historyHeaderTitle = document.getElementById('historyHeaderTitle');
    const sidebarHistoryList = document.getElementById('sidebarHistoryList');

    // Sidebar & Modal Elements
    const sidebar = document.getElementById('sidebar');
    const menuToggle = document.getElementById('menuToggle');
    const closeSidebarBtn = document.getElementById('closeSidebarBtn');
    const openAnalyticsBtn = document.getElementById('openAnalyticsBtn');
    const analyticsModal = document.getElementById('analyticsModal');
    const closeModalBtn = document.getElementById('closeModalBtn');
    const statFaqs = document.getElementById('statFaqs');
    const statMessages = document.getElementById('statMessages');

    let activeSpeakingBtn = null;

    // 1. Initialise - Set Active Room & Load Room History
    switchRoom(currentCategory, false);

    // 2. Room Switch Function
    function switchRoom(category, shouldScroll = true) {
        currentCategory = category;
        localStorage.setItem('intellibot_active_room', category);

        // Update active chip in sidebar
        document.querySelectorAll('.category-chips .chip').forEach(chip => {
            const chipCat = chip.getAttribute('data-category');
            if (chipCat === category) {
                chip.classList.add('active');
            } else {
                chip.classList.remove('active');
            }
        });

        const config = ROOM_CONFIG[category] || ROOM_CONFIG["ALL"];

        // Update Header UI
        if (roomBadge) roomBadge.innerText = config.badge;
        if (roomSubtitle) roomSubtitle.innerText = config.subtitle;
        if (headerIcon) headerIcon.className = config.icon;
        if (userInput) userInput.placeholder = config.placeholder;
        if (historyHeaderTitle) historyHeaderTitle.innerText = `${category.replace(" Programming", "")} Questions`;

        // Load History specifically for this room from MySQL database
        loadRoomHistory(category);

        if (window.innerWidth <= 900) {
            sidebar.classList.remove('open');
        }
    }

    // 3. Category Chip Click Handlers
    document.querySelectorAll('.category-chips .chip').forEach(chip => {
        chip.addEventListener('click', () => {
            const category = chip.getAttribute('data-category');
            if (category) {
                switchRoom(category);
            }
        });
    });

    // 4. Chat Form Submission
    chatForm.addEventListener('submit', (e) => {
        e.preventDefault();
        const text = userInput.value.trim();
        if (text) {
            sendMessage(text);
            userInput.value = '';
        }
    });

    // 5. Send Message Function
    async function sendMessage(text) {
        stopSpeaking(); // Halt ongoing speech immediately
        hideWelcomeCard();

        // Render User Message in UI
        appendMessage('user', text, null, null);
        saveMessageToLocalHistory(currentCategory, 'user', text, null, null);
        showTyping(true);
        suggestionsBar.innerHTML = '';

        try {
            const response = await fetch('/api/chat/message', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({
                    message: text,
                    sessionId: sessionId,
                    category: currentCategory
                })
            });

            if (!response.ok) {
                throw new Error('Server error: ' + response.status);
            }

            const data = await response.json();
            showTyping(false);

            // Render Bot Message
            appendMessage('bot', data.reply, data.intent, data.confidence);
            saveMessageToLocalHistory(currentCategory, 'bot', data.reply, data.intent, data.confidence);

            // Render Suggestions
            if (data.suggestedQuestions && data.suggestedQuestions.length > 0) {
                renderSuggestions(data.suggestedQuestions);
            }

            // Update sidebar search history for this room
            addQueryToSidebarHistory(text);

            // Speak if TTS active
            if (isTtsEnabled) {
                speakText(data.reply);
            }

        } catch (error) {
            console.error('Chat error:', error);
            showTyping(false);
            appendMessage('bot', '⚠️ Sorry, I encountered an issue connecting to the IntelliBot server. Please ensure the backend is running.', 'ERROR', 0.0);
        }
    }

    // 6. Append Message Bubble to UI
    function appendMessage(sender, text, intent, confidence) {
        const row = document.createElement('div');
        row.className = `message-row ${sender}`;

        const currentTime = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });

        if (sender === 'user') {
            row.innerHTML = `
                <div class="msg-avatar"><i class="fa-solid fa-user"></i></div>
                <div class="msg-bubble">
                    <div class="msg-text">${escapeHtml(text)}</div>
                    <div class="msg-meta">
                        <span>${currentTime}</span>
                    </div>
                </div>
            `;
        } else {
            const confidencePercent = Math.round((confidence || 0) * 100);
            const intentHtml = intent ? `<span class="intent-tag">${escapeHtml(intent)}</span>` : '';
            const confidenceHtml = confidence ? `<span class="confidence-tag">${confidencePercent}% Match</span>` : '';

            // Show Gemini AI badge for real-time AI-generated answers
            const isGeminiAnswer = (intent === 'AI_GENERATED');
            const geminiBadge = isGeminiAnswer
                ? `<span class="gemini-badge"><i class="fa-solid fa-wand-magic-sparkles"></i> Gemini AI</span>`
                : '';

            // Format rich markdown: bold, code blocks, bullet points, headers without #
            const formattedText = formatRichMarkdown(text);

            row.innerHTML = `
                <div class="msg-avatar"><i class="fa-solid fa-robot"></i></div>
                <div class="msg-bubble">
                    <div class="msg-text">${formattedText}</div>
                    <div class="msg-meta">
                        ${intentHtml}
                        ${confidenceHtml}
                        ${geminiBadge}
                        <span>${currentTime}</span>
                    </div>
                    <div class="bubble-actions">
                        <button class="btn-feedback" title="Helpful" onclick="markFeedback(this, 'like')"><i class="fa-regular fa-thumbs-up"></i></button>
                        <button class="btn-feedback" title="Not Helpful" onclick="markFeedback(this, 'dislike')"><i class="fa-regular fa-thumbs-down"></i></button>
                        <button class="btn-feedback" title="Copy Answer" onclick="copyMessageText(this)"><i class="fa-regular fa-copy"></i></button>
                        <button class="btn-feedback" title="Read Aloud" onclick="speakFromElement(this)"><i class="fa-solid fa-volume-high"></i></button>
                    </div>
                </div>
            `;
        }

        messagesContainer.appendChild(row);
        scrollToBottom();
    }

    // 7. Render Suggested Question Pills
    function renderSuggestions(suggestions) {
        suggestionsBar.innerHTML = '';
        suggestions.forEach(q => {
            const btn = document.createElement('button');
            btn.className = 'suggestion-pill';
            btn.innerHTML = `<i class="fa-solid fa-arrow-right"></i> ${escapeHtml(q)}`;
            btn.onclick = () => sendMessage(q);
            suggestionsBar.appendChild(btn);
        });
    }

    // Local Storage Helpers for Instant Room History Restoring
    function getLocalHistory(category) {
        try {
            const raw = localStorage.getItem(`intellibot_room_history_${category}`);
            return raw ? JSON.parse(raw) : [];
        } catch (e) {
            return [];
        }
    }

    function saveMessageToLocalHistory(category, sender, message, intent, confidence) {
        try {
            const history = getLocalHistory(category);
            history.push({ sender, message, intent, confidence, time: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' }) });
            localStorage.setItem(`intellibot_room_history_${category}`, JSON.stringify(history));
        } catch (e) {
            console.warn('Local history save error:', e);
        }
    }

    // 8. Load Conversation History specifically for this Category/Room
    async function loadRoomHistory(category) {
        messagesContainer.innerHTML = '';
        suggestionsBar.innerHTML = '';
        sidebarHistoryList.innerHTML = '';

        // Step 1: Instantly restore from Local Storage cache (Zero lag!)
        const localHistory = getLocalHistory(category);
        if (localHistory && localHistory.length > 0) {
            localHistory.forEach(msg => {
                appendMessage(msg.sender, msg.message, msg.intent, msg.confidence);
                if (msg.sender === 'user') {
                    addQueryToSidebarHistory(msg.message, false);
                }
            });
        }

        // Step 2: Sync and verify with Backend MySQL/H2 Database
        try {
            const url = `/api/chat/history/${sessionId}?category=${encodeURIComponent(category)}`;
            const res = await fetch(url);
            if (res.ok) {
                const dbHistory = await res.json();
                if (dbHistory && dbHistory.length > 0) {
                    messagesContainer.innerHTML = '';
                    sidebarHistoryList.innerHTML = '';
                    const synced = [];
                    dbHistory.forEach(msg => {
                        appendMessage(msg.sender.toLowerCase(), msg.message, msg.detectedIntent, msg.confidence);
                        synced.push({
                            sender: msg.sender.toLowerCase(),
                            message: msg.message,
                            intent: msg.detectedIntent,
                            confidence: msg.confidence
                        });
                        if (msg.sender === 'USER') {
                            addQueryToSidebarHistory(msg.message, false);
                        }
                    });
                    localStorage.setItem(`intellibot_room_history_${category}`, JSON.stringify(synced));
                } else if (!localHistory || localHistory.length === 0) {
                    renderRoomWelcomeCard(category);
                }
            } else if (!localHistory || localHistory.length === 0) {
                renderRoomWelcomeCard(category);
            }
        } catch (err) {
            console.log('Backend sync offline, using local cache:', err);
            if (!localHistory || localHistory.length === 0) {
                renderRoomWelcomeCard(category);
            }
        }
    }

    // 9. Render Dynamic Welcome Card for Active Room
    function renderRoomWelcomeCard(category) {
        const config = ROOM_CONFIG[category] || ROOM_CONFIG["ALL"];
        const card = document.createElement('div');
        card.className = 'welcome-card';
        card.id = 'welcomeCard';

        let promptButtonsHtml = '';
        config.prompts.forEach(p => {
            promptButtonsHtml += `
                <button class="prompt-btn" onclick="triggerPrompt('${escapeHtml(p)}')">
                    <i class="fa-solid fa-lightbulb"></i> ${escapeHtml(p)}
                </button>
            `;
        });

        card.innerHTML = `
            <div class="welcome-icon">
                <i class="${config.icon}"></i>
            </div>
            <h3>${config.welcomeTitle}</h3>
            <p>${config.welcomeDesc}</p>
            <div class="quick-prompts">
                ${promptButtonsHtml}
            </div>
        `;

        messagesContainer.appendChild(card);
    }

    function hideWelcomeCard() {
        const card = document.getElementById('welcomeCard');
        if (card) card.remove();
    }

    window.triggerPrompt = function(query) {
        sendMessage(query);
    };

    // 10. Sidebar History List Handlers
    function addQueryToSidebarHistory(query, prepend = true) {
        const emptyItem = sidebarHistoryList.querySelector('.history-empty');
        if (emptyItem) emptyItem.remove();

        // Avoid exact duplicate consecutive items
        const existing = Array.from(sidebarHistoryList.querySelectorAll('.history-item'))
            .find(li => li.innerText.trim() === query.trim());
        if (existing) return;

        const li = document.createElement('li');
        li.className = 'history-item';
        li.title = query;
        li.innerHTML = `<i class="fa-solid fa-message"></i> <span>${escapeHtml(query)}</span>`;
        li.onclick = () => sendMessage(query);

        if (prepend && sidebarHistoryList.firstChild) {
            sidebarHistoryList.insertBefore(li, sidebarHistoryList.firstChild);
        } else {
            sidebarHistoryList.appendChild(li);
        }
    }

    // 11. Clear Conversation History for this Room
    clearChatBtn.addEventListener('click', async () => {
        const roomName = currentCategory.replace(" Programming", "");
        if (confirm(`Are you sure you want to clear conversation history for the ${roomName} room?`)) {
            stopSpeaking();
            try {
                await fetch(`/api/chat/history/${sessionId}?category=${encodeURIComponent(currentCategory)}`, {
                    method: 'DELETE'
                });
                localStorage.removeItem(`intellibot_room_history_${currentCategory}`);
                messagesContainer.innerHTML = '';
                suggestionsBar.innerHTML = '';
                sidebarHistoryList.innerHTML = '<li class="history-empty">No searches yet in this room.</li>';
                renderRoomWelcomeCard(currentCategory);
            } catch (err) {
                alert('Could not clear history: ' + err.message);
            }
        }
    });

    // 12. Text-to-Speech (TTS) with Instant Stop Controls
    ttsToggleBtn.addEventListener('click', () => {
        isTtsEnabled = !isTtsEnabled;
        ttsToggleBtn.style.color = isTtsEnabled ? 'var(--brand-blue)' : '';
        if (!isTtsEnabled) stopSpeaking();
        alert(isTtsEnabled ? '🔊 Voice narration activated.' : '🔇 Voice narration muted.');
    });

    if (stopTtsBtn) {
        stopTtsBtn.addEventListener('click', () => {
            stopSpeaking();
        });
    }

    window.stopSpeaking = function() {
        if ('speechSynthesis' in window) {
            window.speechSynthesis.cancel();
        }
        if (stopTtsBtn) {
            stopTtsBtn.style.display = 'none';
        }
        if (activeSpeakingBtn) {
            activeSpeakingBtn.classList.remove('speaking');
            activeSpeakingBtn.innerHTML = '<i class="fa-solid fa-volume-high"></i>';
            activeSpeakingBtn = null;
        }
    };

    document.addEventListener('keydown', (e) => {
        if (e.key === 'Escape') {
            stopSpeaking();
        }
    });

    // Clean text for speech synthesis (strips markdown, code blocks, #, *, etc.)
    function cleanTextForSpeech(raw) {
        if (!raw) return '';
        let speech = raw;
        speech = speech.replace(/```[\s\S]*?```/g, ' [Code example] ');
        speech = speech.replace(/`([^`]+)`/g, '$1');
        speech = speech.replace(/#+/g, '');
        speech = speech.replace(/\*+/g, '');
        speech = speech.replace(/_+/g, '');
        speech = speech.replace(/^[•\-\*]\s+/gm, '');
        speech = speech.replace(/[•\-\*]/g, ' ');
        speech = speech.replace(/\\text\{([^}]+)\}/g, '$1');
        speech = speech.replace(/\\[a-zA-Z]+/g, ' ');
        speech = speech.replace(/[{}\[\]|<>~^=]/g, ' ');
        speech = speech.replace(/\s+/g, ' ').trim();
        return speech;
    }

    window.speakText = function(text, btn) {
        if (!('speechSynthesis' in window)) return;

        if (btn && btn.classList.contains('speaking')) {
            stopSpeaking();
            return;
        }

        stopSpeaking();

        const cleanedSpeechText = cleanTextForSpeech(text);
        const utterance = new SpeechSynthesisUtterance(cleanedSpeechText);
        utterance.rate = 1.0;
        utterance.pitch = 1.0;

        if (stopTtsBtn) {
            stopTtsBtn.style.display = 'inline-flex';
        }

        if (btn) {
            activeSpeakingBtn = btn;
            btn.classList.add('speaking');
            btn.innerHTML = '<i class="fa-solid fa-square"></i> Stop';
        }

        utterance.onend = () => stopSpeaking();
        utterance.onerror = () => stopSpeaking();

        window.speechSynthesis.speak(utterance);
    };

    window.speakFromElement = function(btn) {
        const text = btn.closest('.msg-bubble').querySelector('.msg-text').innerText;
        window.speakText(text, btn);
    };

    // 13. Voice Input (Speech-to-Text via Web Speech API)
    const SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
    if (SpeechRecognition) {
        const recognition = new SpeechRecognition();
        recognition.continuous = false;
        recognition.lang = 'en-US';
        recognition.interimResults = false;

        voiceBtn.addEventListener('click', () => {
            if (voiceBtn.classList.contains('recording')) {
                recognition.stop();
            } else {
                try {
                    recognition.start();
                    voiceBtn.classList.add('recording');
                } catch (e) {
                    console.error('Speech recognition error:', e);
                }
            }
        });

        recognition.onresult = (event) => {
            const transcript = event.results[0][0].transcript;
            userInput.value = transcript;
            voiceBtn.classList.remove('recording');
            sendMessage(transcript);
            userInput.value = '';
        };

        recognition.onend = () => voiceBtn.classList.remove('recording');
        recognition.onerror = () => voiceBtn.classList.remove('recording');
    } else {
        voiceBtn.title = 'Speech Recognition is not supported by your browser.';
        voiceBtn.style.opacity = '0.5';
    }

    // 14. Feedback & Copy Handlers
    window.markFeedback = function(btn, type) {
        const parent = btn.parentElement;
        parent.querySelectorAll('.btn-feedback').forEach(b => b.classList.remove('active'));
        btn.classList.add('active');
        btn.innerHTML = type === 'like' ? '<i class="fa-solid fa-thumbs-up"></i>' : '<i class="fa-solid fa-thumbs-down"></i>';
    };

    window.copyMessageText = function(btn) {
        const text = btn.closest('.msg-bubble').querySelector('.msg-text').innerText;
        navigator.clipboard.writeText(text).then(() => {
            const original = btn.innerHTML;
            btn.innerHTML = '<i class="fa-solid fa-check"></i>';
            setTimeout(() => { btn.innerHTML = original; }, 1800);
        });
    };

    // 15. Mobile Drawer Controls
    if (menuToggle) {
        menuToggle.addEventListener('click', () => sidebar.classList.add('open'));
    }
    if (closeSidebarBtn) {
        closeSidebarBtn.addEventListener('click', () => sidebar.classList.remove('open'));
    }

    // 16. Analytics Modal
    openAnalyticsBtn.addEventListener('click', async () => {
        try {
            const res = await fetch('/api/chat/analytics');
            if (res.ok) {
                const data = await res.json();
                statFaqs.innerText = data.totalFaqs || '60+';
                statMessages.innerText = data.totalMessages || '0';
            }
        } catch (e) {
            console.log('Analytics loading offline.');
        }
        analyticsModal.classList.add('open');
    });

    closeModalBtn.addEventListener('click', () => analyticsModal.classList.remove('open'));
    analyticsModal.addEventListener('click', (e) => {
        if (e.target === analyticsModal) analyticsModal.classList.remove('open');
    });

    // 17. Utilities
    function showTyping(show) {
        typingIndicator.style.display = show ? 'flex' : 'none';
        if (show) scrollToBottom();
    }

    function scrollToBottom() {
        messagesContainer.scrollTop = messagesContainer.scrollHeight;
    }

    function formatRichMarkdown(raw) {
        if (!raw) return '';
        const codeBlocks = [];
        let text = raw.replace(/```([a-zA-Z]*)\n?([\s\S]*?)```/g, (match, lang, code) => {
            const placeholder = `__CODE_BLOCK_${codeBlocks.length}__`;
            codeBlocks.push(`<pre><code class="language-${lang}">${escapeHtml(code.trim())}</code></pre>`);
            return placeholder;
        });

        text = escapeHtml(text);
        text = text.replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>');
        text = text.replace(/`([^`]+)`/g, '<code>$1</code>');
        text = text.replace(/^#{1,6}\s*(.*$)/gim, '<h4>$1</h4>');
        text = text.replace(/#+/g, '');
        text = text.replace(/\n/g, '<br>');

        codeBlocks.forEach((block, idx) => {
            text = text.replace(`__CODE_BLOCK_${idx}__`, block);
        });

        return text;
    }

    function escapeHtml(string) {
        if (!string) return '';
        const entityMap = {
            '&': '&amp;',
            '<': '&lt;',
            '>': '&gt;',
            '"': '&quot;',
            "'": '&#39;'
        };
        return String(string).replace(/[&<>"']/g, s => entityMap[s]);
    }
});
