/**
 * Backend-Integrated Legal Information Search Engine
 * --------------------------------------------------
 * Calls GET /api/search?q=... via PortalAPI to search verified rights,
 * free legal-aid entries, official resources, and FAQs stored in the database.
 */
window.PortalSearch = (function () {
  const MAX_QUERY_LENGTH = 200;

  function escapeHtml(str) {
    return window.PortalAPI
      ? window.PortalAPI.escapeHtml(str)
      : String(str == null ? "" : str)
          .replace(/&/g, "&amp;")
          .replace(/</g, "&lt;")
          .replace(/>/g, "&gt;")
          .replace(/"/g, "&quot;");
  }

  function truncate(str, max) {
    const text = String(str || "");
    return text.length > max ? text.slice(0, max - 1) + "…" : text;
  }

  function renderLoading(container, query) {
    if (!container) return;
    container.classList.add("visible");
    container.innerHTML = `
      <div class="search-results-header">
        <strong>Searching verified portal records for "${escapeHtml(query)}"…</strong>
      </div>
      <div class="loading-inline">
        <span class="spinner" aria-hidden="true"></span>
        <span>Querying Legal Aid Portal database…</span>
      </div>
    `;
  }

  function renderError(container, message) {
    if (!container) return;
    container.classList.add("visible");
    container.innerHTML = `
      <div class="notice-box error-box" role="alert">
        <div>
          <p><strong>Search unavailable:</strong> ${escapeHtml(message)}</p>
        </div>
      </div>
    `;
  }

  function renderResultsInto(container, searchResponse, rawQuery) {
    if (!container) return;
    const trimmed = (rawQuery || "").trim();
    if (!trimmed) {
      container.classList.remove("visible");
      container.innerHTML = "";
      return;
    }

    container.classList.add("visible");
    const results = (searchResponse && Array.isArray(searchResponse.results)) ? searchResponse.results : [];

    if (results.length === 0) {
      container.innerHTML = `
        <div class="search-results-header">
          <strong>No matching topics found for "${escapeHtml(trimmed)}"</strong>
        </div>
        <div class="notice-box info">
          <div>
            <p><strong>Helpful suggestions:</strong> Try broader keywords like <em>fundamental rights</em>, <em>free legal aid</em>, <em>consumer</em>, <em>women</em>, <em>Karnataka</em>, or <em>Zero FIR</em>. This keyword search checks verified portal records (not AI).</p>
            <p style="margin-top:8px;">For official full-text statutes, visit <a href="https://www.indiacode.nic.in/" target="_blank" rel="noopener noreferrer">India Code</a> or call NALSA Helpline <strong>15100</strong>.</p>
          </div>
        </div>
      `;
      return;
    }

    const cardsHtml = results
      .slice(0, 12)
      .map((r) => {
        const href = window.PortalAPI
          ? window.PortalAPI.mapPageIdentifierToHref(r.pageIdentifier, r.id)
          : "index.html";
        return `
          <a class="result-card" href="${href}">
            <div>
              <span class="result-badge">${escapeHtml(r.contentType)} • ${escapeHtml(r.category)}</span>
              <h4 style="margin:0 0 6px;font-size:1rem;">${escapeHtml(r.title)}</h4>
              <p style="margin:0;font-size:0.86rem;color:var(--text-secondary);">${escapeHtml(truncate(r.description, 125))}</p>
            </div>
            <span style="font-size:0.84rem;font-weight:700;color:var(--gold-600);">Open guide &rarr;</span>
          </a>
        `;
      })
      .join("");

    const total = typeof searchResponse.totalResults === "number" ? searchResponse.totalResults : results.length;

    container.innerHTML = `
      <div class="search-results-header">
        <strong>Showing ${total} verified database match${total === 1 ? "" : "es"} for "${escapeHtml(trimmed)}"</strong>
        <span style="font-size:0.8rem;color:var(--text-muted);">Backend keyword search (non-AI)</span>
      </div>
      <div class="search-results-grid">${cardsHtml}</div>
    `;
  }

  function wireSearchBar(formSelector, inputSelector, resultsSelector, clearBtnSelector) {
    const form = document.querySelector(formSelector);
    const input = document.querySelector(inputSelector);
    const resultsBox = document.querySelector(resultsSelector);
    const clearBtn = clearBtnSelector ? document.querySelector(clearBtnSelector) : null;

    if (!form || !input || !resultsBox) return;

    let debounceTimer = null;
    let activeRequestId = 0;

    async function execute(immediate = true) {
      const val = input.value;
      const trimmed = val.trim();
      if (clearBtn) clearBtn.classList.toggle("visible", trimmed.length > 0);

      if (!trimmed) {
        activeRequestId++;
        resultsBox.classList.remove("visible");
        resultsBox.innerHTML = "";
        return;
      }

      if (trimmed.length > MAX_QUERY_LENGTH) {
        renderError(resultsBox, `Search query must not exceed ${MAX_QUERY_LENGTH} characters.`);
        return;
      }

      const requestId = ++activeRequestId;
      if (immediate) {
        renderLoading(resultsBox, trimmed);
      }

      try {
        const data = await window.PortalAPI.searchPortal(trimmed);
        if (requestId !== activeRequestId) return;
        renderResultsInto(resultsBox, data, trimmed);
      } catch (err) {
        if (requestId !== activeRequestId) return;
        renderError(resultsBox, err.message || "Failed to search portal records.");
      }
    }

    form.addEventListener("submit", (e) => {
      e.preventDefault();
      clearTimeout(debounceTimer);
      if (!input.value.trim()) {
        renderError(resultsBox, "Please enter a keyword or legal topic to search.");
        return;
      }
      execute(true);
    });

    input.addEventListener("input", () => {
      const trimmed = input.value.trim();
      if (clearBtn) clearBtn.classList.toggle("visible", trimmed.length > 0);
      clearTimeout(debounceTimer);
      if (!trimmed) {
        activeRequestId++;
        resultsBox.classList.remove("visible");
        resultsBox.innerHTML = "";
        return;
      }
      debounceTimer = setTimeout(() => execute(true), 260);
    });

    if (clearBtn) {
      clearBtn.addEventListener("click", () => {
        clearTimeout(debounceTimer);
        input.value = "";
        execute(true);
        input.focus();
      });
    }

    return {
      execute: () => {
        clearTimeout(debounceTimer);
        return execute(true);
      }
    };
  }

  return {
    renderResultsInto,
    wireSearchBar
  };
})();
