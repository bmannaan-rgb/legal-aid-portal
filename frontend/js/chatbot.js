/**
 * Rule-Based Legal Information Assistant (Backend Integrated)
 * -----------------------------------------------------------
 * Connects to POST /api/chatbot/message via PortalAPI.
 * Displays clear disclaimers that responses are rule-based general
 * legal awareness information (not AI and not personalised legal advice).
 */
(function () {
  const MAX_MESSAGE_LENGTH = 500;
  const DEFAULT_SUGGESTIONS = [
    "What is free legal aid?",
    "What are my rights if arrested by police?",
    "What is a Zero FIR?",
    "Where can I find official legal-aid contacts?"
  ];

  const PortalChatbotAPI = {
    async getReply(userMessage) {
      const clean = (userMessage || "").trim();
      if (!clean) {
        throw new Error("Please enter a question before sending.");
      }
      if (clean.length > MAX_MESSAGE_LENGTH) {
        throw new Error(`Message must not exceed ${MAX_MESSAGE_LENGTH} characters.`);
      }
      return await window.PortalAPI.sendChatbotMessage(clean);
    }
  };

  function mountChatbot() {
    if (document.getElementById("portal-chatbot-root")) return;

    const root = document.createElement("div");
    root.id = "portal-chatbot-root";
    root.innerHTML = `
      <button type="button" class="chatbot-launcher" id="chatbot-toggle" aria-expanded="false" aria-controls="chatbot-window">
        <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
          <path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z"></path>
        </svg>
        <span>Rights Assistant</span>
      </button>

      <section class="chatbot-window" id="chatbot-window" aria-label="Rights Information Assistant" role="dialog" aria-modal="false">
        <div class="chatbot-header">
          <div>
            <div class="chatbot-header-title">Legal Info Assistant</div>
            <div class="chatbot-header-sub">Rule-based portal guide • Not AI • Not legal advice</div>
          </div>
          <div class="chatbot-header-actions">
            <button type="button" class="chatbot-icon-btn" id="chatbot-reset" title="Reset conversation" aria-label="Reset conversation">
              <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><polyline points="1 4 1 10 7 10"></polyline><path d="M3.51 15a9 9 0 1 0 2.13-9.36L1 10"></path></svg>
            </button>
            <button type="button" class="chatbot-icon-btn" id="chatbot-close" title="Close assistant" aria-label="Close assistant">
              <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><line x1="18" y1="6" x2="6" y2="18"></line><line x1="6" y1="6" x2="18" y2="18"></line></svg>
            </button>
          </div>
        </div>

        <div class="chatbot-disclaimer">
          <strong>Disclaimer:</strong> Provides general legal awareness information only via predefined rules—not connected to generative AI and not personalised legal advice.
        </div>

        <div class="chatbot-messages" id="chatbot-messages" aria-live="polite"></div>

        <div class="chatbot-suggestions" id="chatbot-suggestions" aria-label="Suggested questions"></div>

        <form class="chatbot-form" id="chatbot-form">
          <label for="chatbot-input" class="sr-only">Ask a general legal awareness question</label>
          <input type="text" id="chatbot-input" class="chatbot-input" maxlength="500" placeholder="Ask about rights or legal aid..." autocomplete="off" />
          <button type="submit" id="chatbot-send-btn" class="btn btn-primary btn-sm">Send</button>
        </form>
      </section>
    `;

    document.body.appendChild(root);

    const toggleBtn = document.getElementById("chatbot-toggle");
    const win = document.getElementById("chatbot-window");
    const closeBtn = document.getElementById("chatbot-close");
    const resetBtn = document.getElementById("chatbot-reset");
    const form = document.getElementById("chatbot-form");
    const input = document.getElementById("chatbot-input");
    const sendBtn = document.getElementById("chatbot-send-btn");
    const messagesEl = document.getElementById("chatbot-messages");
    const suggestionsEl = document.getElementById("chatbot-suggestions");

    function renderSuggestions(questions) {
      const list = Array.isArray(questions) && questions.length > 0 ? questions : DEFAULT_SUGGESTIONS;
      suggestionsEl.innerHTML = list
        .slice(0, 4)
        .map(
          (q) =>
            `<button type="button" class="chip-btn" data-chat-suggest="${window.PortalAPI.escapeHtml(q)}">${window.PortalAPI.escapeHtml(q)}</button>`
        )
        .join("");

      suggestionsEl.querySelectorAll("[data-chat-suggest]").forEach((chip) => {
        chip.addEventListener("click", () => {
          handleQuestion(chip.getAttribute("data-chat-suggest"));
        });
      });
    }

    function appendMessage(sender, text, options = {}) {
      const div = document.createElement("div");
      div.className = `chat-msg ${sender}${options.isError ? " error" : ""}`;

      if (options.topic) {
        const badge = document.createElement("div");
        badge.className = "chat-topic-badge";
        badge.textContent = options.topic;
        div.appendChild(badge);
      }

      const p = document.createElement("span");
      p.textContent = text;
      div.appendChild(p);

      if (options.linkLabel && options.linkHref) {
        div.appendChild(document.createElement("br"));
        const a = document.createElement("a");
        a.href = options.linkHref;
        a.textContent = options.linkLabel + " →";
        div.appendChild(a);
      }

      if (options.officialSourceUrl) {
        div.appendChild(document.createElement("br"));
        const ext = document.createElement("a");
        ext.href = options.officialSourceUrl;
        ext.target = "_blank";
        ext.rel = "noopener noreferrer";
        ext.textContent = "Official Source ↗";
        div.appendChild(ext);
      }

      messagesEl.appendChild(div);
      messagesEl.scrollTop = messagesEl.scrollHeight;
      return div;
    }

    function appendTypingIndicator() {
      const div = document.createElement("div");
      div.className = "chat-msg bot chat-typing";
      div.innerHTML = `<span class="spinner" aria-hidden="true"></span> <span>Checking portal information…</span>`;
      messagesEl.appendChild(div);
      messagesEl.scrollTop = messagesEl.scrollHeight;
      return div;
    }

    function addWelcome() {
      messagesEl.innerHTML = "";
      appendMessage(
        "bot",
        "Welcome to the Legal Aid & Rights Awareness Portal! Ask a general question below or tap a suggested topic to view verified portal information."
      );
      renderSuggestions(DEFAULT_SUGGESTIONS);
    }

    function getRelatedPageLabel(pageIdentifier) {
      switch (pageIdentifier) {
        case "know-your-rights":
          return "Explore Know Your Rights";
        case "free-legal-aid":
          return "Open Free Legal Aid Guide";
        case "contact-resources":
          return "View Contact & Resources";
        case "faq":
          return "Browse Frequently Asked Questions";
        case "home":
          return "Go to Home Page";
        default:
          return "View Related Page";
      }
    }

    let isSending = false;

    async function handleQuestion(text) {
      const clean = (text || "").trim();
      if (!clean || isSending) return;

      appendMessage("user", clean);
      input.value = "";
      isSending = true;
      sendBtn.disabled = true;
      const typingEl = appendTypingIndicator();

      try {
        const res = await PortalChatbotAPI.getReply(clean);
        typingEl.remove();

        const linkHref = res.relatedPage
          ? window.PortalAPI.mapPageIdentifierToHref(res.relatedPage)
          : null;
        const linkLabel = res.relatedPage ? getRelatedPageLabel(res.relatedPage) : null;

        appendMessage("bot", res.reply, {
          topic: res.topic,
          linkLabel,
          linkHref,
          officialSourceUrl: res.officialSourceUrl
        });

        if (Array.isArray(res.suggestedQuestions) && res.suggestedQuestions.length > 0) {
          renderSuggestions(res.suggestedQuestions);
        }
      } catch (err) {
        typingEl.remove();
        appendMessage(
          "bot",
          err.message || "Could not process your question right now. Please try again.",
          { isError: true }
        );
      } finally {
        isSending = false;
        sendBtn.disabled = false;
      }
    }

    function setOpen(open) {
      win.classList.toggle("open", open);
      toggleBtn.setAttribute("aria-expanded", String(open));
      if (open) input.focus();
    }

    toggleBtn.addEventListener("click", () => {
      setOpen(!win.classList.contains("open"));
    });

    closeBtn.addEventListener("click", () => setOpen(false));
    resetBtn.addEventListener("click", addWelcome);

    form.addEventListener("submit", (e) => {
      e.preventDefault();
      handleQuestion(input.value);
    });

    addWelcome();
  }

  document.addEventListener("DOMContentLoaded", mountChatbot);
  window.PortalChatbotAPI = PortalChatbotAPI;
})();
