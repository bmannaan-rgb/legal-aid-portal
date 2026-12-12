/**
 * Main Portal Interactions & Backend-Integrated Page Initializers
 * ---------------------------------------------------------------
 * Handles:
 *  - Active nav highlighting & mobile menu toggle
 *  - Global Search Modal (connected to /api/search)
 *  - Back-to-top button
 *  - Page-specific dynamic views (Home, Know Your Rights, Free Legal Aid, Resources, FAQ)
 */
(function () {
  const esc = (str) =>
    window.PortalAPI ? window.PortalAPI.escapeHtml(str) : String(str == null ? "" : str);

  const LEGACY_CATEGORY_MAP = {
    fundamental: "Fundamental Rights",
    consumer: "Consumer Rights",
    women: "Women's Rights",
    children: "Children's Rights",
    senior: "Senior Citizens' Rights",
    workers: "Workers' Rights",
    police: "Rights related to police and legal procedures"
  };

  const LEGACY_TOPIC_TITLE_MAP = {
    "fundamental-equality": "Equality",
    "fundamental-liberty": "Personal Liberty",
    "fundamental-remedies": "Equal Justice",
    "consumer-protection": "Consumer",
    "women-domestic-violence": "Domestic Violence",
    "women-workplace": "POSH",
    "children-education": "Education",
    "children-protection": "Child Labour",
    "senior-maintenance": "Senior Citizens",
    "workers-protections": "Wages",
    "police-arrest": "Arrest",
    "police-fir": "Zero FIR"
  };

  function renderLoadingState(container, message = "Loading verified information…") {
    if (!container) return;
    container.innerHTML = `
      <div class="loading-panel" role="status" aria-live="polite">
        <span class="spinner" aria-hidden="true"></span>
        <span>${esc(message)}</span>
      </div>
    `;
  }

  function renderErrorState(container, message, onRetry) {
    if (!container) return;
    container.innerHTML = `
      <div class="notice-box error-box" role="alert">
        <div style="flex:1;">
          <p><strong>Unable to load data:</strong> ${esc(message)}</p>
          ${onRetry ? '<button type="button" class="btn btn-outline btn-sm" data-retry-btn style="margin-top:12px;">Retry</button>' : ""}
        </div>
      </div>
    `;
    if (onRetry) {
      const btn = container.querySelector("[data-retry-btn]");
      if (btn) btn.addEventListener("click", onRetry);
    }
  }

  function initNavigation() {
    const mobileBtn = document.getElementById("mobile-menu-toggle");
    const mobileNav = document.getElementById("mobile-nav");
    if (mobileBtn && mobileNav) {
      mobileBtn.addEventListener("click", () => {
        const open = mobileNav.classList.toggle("open");
        mobileBtn.setAttribute("aria-expanded", String(open));
      });
    }

    const currentPage = window.location.pathname.split("/").pop() || "index.html";
    document.querySelectorAll("[data-nav-page]").forEach((link) => {
      const target = link.getAttribute("data-nav-page");
      link.classList.toggle("active", target === currentPage);
    });
  }

  function initBackToTop() {
    const btn = document.getElementById("back-to-top");
    if (!btn) return;
    window.addEventListener("scroll", () => {
      btn.classList.toggle("visible", window.scrollY > 360);
    });
    btn.addEventListener("click", () => {
      window.scrollTo({ top: 0, behavior: "smooth" });
    });
  }

  function initGlobalSearchModal() {
    if (document.getElementById("global-search-modal")) return;

    const modal = document.createElement("div");
    modal.id = "global-search-modal";
    modal.className = "modal-backdrop";
    modal.setAttribute("role", "dialog");
    modal.setAttribute("aria-modal", "true");
    modal.setAttribute("aria-label", "Search portal information");

    modal.innerHTML = `
      <div class="modal-dialog search-modal-dialog">
        <div class="modal-header">
          <div>
            <h2 style="font-size:1.35rem;margin-bottom:4px;">Search Portal Information</h2>
            <p style="margin:0;font-size:0.86rem;color:var(--text-muted);">Searches verified portal topics, legal-aid services, resources, and FAQs via the backend API (not AI-powered).</p>
          </div>
          <button type="button" class="modal-close" id="global-search-close" aria-label="Close search">✕</button>
        </div>

        <form class="search-form" id="global-search-form">
          <div class="search-input-wrap">
            <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="11" cy="11" r="8"></circle><line x1="21" y1="21" x2="16.65" y2="16.65"></line></svg>
            <input type="search" id="global-search-input" class="search-input" placeholder="What legal information are you looking for?" />
            <button type="button" id="global-search-clear" class="search-clear-btn" aria-label="Clear search">✕</button>
          </div>
          <button type="submit" class="btn btn-primary">Search</button>
        </form>

        <div class="chip-row" aria-label="Example searches">
          <button type="button" class="chip-btn" data-global-chip="fundamental rights">Fundamental rights</button>
          <button type="button" class="chip-btn" data-global-chip="free legal aid">Free legal aid</button>
          <button type="button" class="chip-btn" data-global-chip="consumer rights">Consumer rights</button>
          <button type="button" class="chip-btn" data-global-chip="women">Women's rights</button>
          <button type="button" class="chip-btn" data-global-chip="Karnataka">Karnataka assistance</button>
        </div>

        <div id="global-search-results" class="search-results-box"></div>
      </div>
    `;

    document.body.appendChild(modal);

    const input = document.getElementById("global-search-input");
    const closeBtn = document.getElementById("global-search-close");
    const wired = window.PortalSearch
      ? window.PortalSearch.wireSearchBar(
          "#global-search-form",
          "#global-search-input",
          "#global-search-results",
          "#global-search-clear"
        )
      : null;

    function openModal() {
      modal.classList.add("open");
      setTimeout(() => input.focus(), 50);
    }

    function closeModal() {
      modal.classList.remove("open");
    }

    document.querySelectorAll("[data-open-search]").forEach((btn) => {
      btn.addEventListener("click", openModal);
    });

    closeBtn.addEventListener("click", closeModal);
    modal.addEventListener("click", (e) => {
      if (e.target === modal) closeModal();
    });
    const globalResults = document.getElementById("global-search-results");
    if (globalResults) {
      globalResults.addEventListener("click", (e) => {
        if (e.target.closest("a.result-card")) closeModal();
      });
    }
    document.addEventListener("keydown", (e) => {
      if (e.key === "Escape" && modal.classList.contains("open")) closeModal();
    });

    modal.querySelectorAll("[data-global-chip]").forEach((chip) => {
      chip.addEventListener("click", () => {
        input.value = chip.getAttribute("data-global-chip");
        if (wired) wired.execute();
      });
    });
  }

  function initAccordions(root = document) {
    root.querySelectorAll(".accordion-trigger").forEach((trigger) => {
      trigger.addEventListener("click", () => {
        const item = trigger.closest(".accordion-item");
        const isOpen = item.classList.toggle("open");
        trigger.setAttribute("aria-expanded", String(isOpen));
      });
    });
  }

  async function initHomePage() {
    const heroForm = document.getElementById("hero-search-form");
    if (!heroForm) return;

    if (window.PortalSearch) {
      const input = document.getElementById("hero-search-input");
      const wired = window.PortalSearch.wireSearchBar(
        "#hero-search-form",
        "#hero-search-input",
        "#hero-search-results",
        "#hero-search-clear"
      );

      document.querySelectorAll("[data-hero-chip]").forEach((chip) => {
        chip.addEventListener("click", () => {
          input.value = chip.getAttribute("data-hero-chip");
          if (wired) wired.execute();
          document
            .getElementById("hero-search-results")
            .scrollIntoView({ behavior: "smooth", block: "nearest" });
        });
      });
    }

    initAccordions();

    // Populate Featured Legal Rights from backend
    const featuredGrid = document.getElementById("home-featured-rights");
    if (featuredGrid && window.PortalAPI) {
      try {
        const rights = await window.PortalAPI.getRights();
        if (Array.isArray(rights) && rights.length > 0) {
          featuredGrid.innerHTML = rights
            .slice(0, 6)
            .map(
              (r) => `
              <a href="rights.html?id=${encodeURIComponent(r.id)}" class="card card-interactive">
                <span class="result-badge">${esc(r.category)}</span>
                <h3>${esc(r.title)}</h3>
                <p>${esc(r.shortDescription)}</p>
                <span class="card-footer-link">Open topic &rarr;</span>
              </a>
            `
            )
            .join("");
        }
      } catch (_) {
        // Keep server-rendered / static fallback cards if backend is temporarily offline
      }
    }

    // Populate Quick FAQ Preview from backend
    const faqPreview = document.getElementById("home-faq-preview");
    if (faqPreview && window.PortalAPI) {
      try {
        const faqs = await window.PortalAPI.getFaqs();
        if (Array.isArray(faqs) && faqs.length > 0) {
          faqPreview.innerHTML = faqs
            .slice(0, 3)
            .map(
              (faq, idx) => `
              <div class="accordion-item ${idx === 0 ? "open" : ""}">
                <button type="button" class="accordion-trigger" aria-expanded="${idx === 0}">
                  <span>${esc(faq.question)}</span>
                  <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2"><polyline points="6 9 12 15 18 9"></polyline></svg>
                </button>
                <div class="accordion-panel">
                  ${esc(faq.answer)}
                </div>
              </div>
            `
            )
            .join("");
          initAccordions(faqPreview);
        }
      } catch (_) {
        // Keep fallback FAQ items on error
      }
    }

    // Populate Official Resources Preview from backend
    const resourcesPreview = document.getElementById("home-resources-preview");
    if (resourcesPreview && window.PortalAPI) {
      try {
        const resources = await window.PortalAPI.getResources();
        if (Array.isArray(resources) && resources.length > 0) {
          resourcesPreview.innerHTML = resources
            .slice(0, 3)
            .map((res) => {
              const label = res.officialWebsiteUrl
                .replace(/^https?:\/\//, "")
                .replace(/\/$/, "");
              return `
                <div class="card">
                  <h3>${esc(res.organisationName)}</h3>
                  <p>${esc(res.description)}</p>
                  <a href="${esc(res.officialWebsiteUrl)}" target="_blank" rel="noopener noreferrer" class="card-footer-link">${esc(label)} ↗</a>
                </div>
              `;
            })
            .join("");
        }
      } catch (_) {
        // Keep fallback preview cards on error
      }
    }
  }

  async function initRightsPage() {
    const grid = document.getElementById("rights-topics-grid");
    if (!grid || !window.PortalAPI) return;

    const filterBar = document.getElementById("rights-filter-bar");
    const searchInput = document.getElementById("rights-filter-input");
    const modal = document.getElementById("right-detail-modal");
    const modalBody = document.getElementById("right-detail-body");
    const modalClose = document.getElementById("right-detail-close");

    const params = new URLSearchParams(window.location.search);
    const rawCatParam = params.get("category");
    let activeCategory = rawCatParam
      ? LEGACY_CATEGORY_MAP[rawCatParam.toLowerCase()] || rawCatParam
      : "all";
    const requestedId = params.get("id");
    const requestedTopic = params.get("topic");

    let categories = [];
    let currentKeyword = "";
    let debounceTimer = null;

    function renderFilters() {
      if (!filterBar) return;
      const allCats = ["all", ...categories];
      filterBar.innerHTML = allCats
        .map(
          (cat) => `
          <button type="button" class="filter-pill ${cat.toLowerCase() === activeCategory.toLowerCase() ? "active" : ""}" data-cat="${esc(cat)}">
            ${cat === "all" ? "All Categories" : esc(cat)}
          </button>`
        )
        .join("");

      filterBar.querySelectorAll("[data-cat]").forEach((btn) => {
        btn.addEventListener("click", () => {
          activeCategory = btn.getAttribute("data-cat");
          currentKeyword = "";
          if (searchInput) searchInput.value = "";
          renderFilters();
          loadRights();
        });
      });
    }

    function renderDetailModal(topic) {
      if (!topic || !modal || !modalBody) return;
      modalBody.innerHTML = `
        <span class="result-badge">${esc(topic.category)}</span>
        <h2 style="font-size:1.55rem;margin-bottom:14px;">${esc(topic.title)}</h2>
        <div class="detail-block">
          <h4>Overview</h4>
          <p>${esc(topic.shortDescription)}</p>
        </div>
        <div class="detail-block">
          <h4>Detailed Explanation</h4>
          <p>${esc(topic.detailedExplanation)}</p>
        </div>
        ${
          topic.relevantLegalProvision
            ? `<div class="detail-block">
                <h4>Verified Legal Provisions</h4>
                <p>${esc(topic.relevantLegalProvision)}</p>
              </div>`
            : ""
        }
        <div style="display:flex;flex-wrap:wrap;justify-content:space-between;align-items:center;gap:12px;margin-top:18px;">
          <span style="font-size:0.8rem;color:var(--text-muted);">General awareness summary — not formal legal advice.</span>
          <a href="${esc(topic.officialSourceUrl)}" target="_blank" rel="noopener noreferrer" class="btn btn-primary btn-sm">
            Official Source: ${esc(topic.officialSourceName)} ↗
          </a>
        </div>
      `;
      modal.classList.add("open");
    }

    async function openDetailById(id) {
      if (!modal || !modalBody) return;
      modalBody.innerHTML = `
        <div class="loading-panel">
          <span class="spinner" aria-hidden="true"></span>
          <span>Loading topic details…</span>
        </div>
      `;
      modal.classList.add("open");
      try {
        const topic = await window.PortalAPI.getRightById(id);
        renderDetailModal(topic);
      } catch (err) {
        renderErrorState(modalBody, err.message || "Could not load legal right details.");
      }
    }

    function renderRightsCards(list) {
      if (!Array.isArray(list) || list.length === 0) {
        grid.innerHTML = `
          <div class="notice-box info" style="grid-column:1 / -1;">
            <p>No legal rights matched your current filter. Try selecting <strong>All Categories</strong> or another keyword.</p>
          </div>
        `;
        return;
      }

      grid.innerHTML = list
        .map(
          (topic) => `
          <article class="card card-interactive" tabindex="0" role="button" data-topic-id="${esc(topic.id)}" aria-label="Read details about ${esc(topic.title)}">
            <div>
              <span class="result-badge">${esc(topic.category)}</span>
              <h3>${esc(topic.title)}</h3>
              <p>${esc(topic.shortDescription)}</p>
            </div>
            <span class="card-footer-link">View full explanation &rarr;</span>
          </article>
        `
        )
        .join("");

      grid.querySelectorAll("[data-topic-id]").forEach((card) => {
        const id = card.getAttribute("data-topic-id");
        card.addEventListener("click", () => openDetailById(id));
        card.addEventListener("keydown", (e) => {
          if (e.key === "Enter" || e.key === " ") {
            e.preventDefault();
            openDetailById(id);
          }
        });
      });
    }

    async function loadRights() {
      renderLoadingState(grid, "Loading legal rights from database…");
      try {
        let items;
        if (currentKeyword) {
          items = await window.PortalAPI.searchRights(currentKeyword);
        } else if (activeCategory !== "all") {
          items = await window.PortalAPI.getRightsByCategory(activeCategory);
        } else {
          items = await window.PortalAPI.getRights();
        }
        renderRightsCards(items);
        return items;
      } catch (err) {
        renderErrorState(grid, err.message || "Failed to load legal rights.", loadRights);
        return [];
      }
    }

    if (modal && modalClose) {
      modalClose.addEventListener("click", () => modal.classList.remove("open"));
      modal.addEventListener("click", (e) => {
        if (e.target === modal) modal.classList.remove("open");
      });
      document.addEventListener("keydown", (e) => {
        if (e.key === "Escape" && modal.classList.contains("open")) {
          modal.classList.remove("open");
        }
      });
    }

    if (searchInput) {
      searchInput.addEventListener("input", () => {
        clearTimeout(debounceTimer);
        debounceTimer = setTimeout(() => {
          currentKeyword = searchInput.value.trim();
          if (currentKeyword) {
            activeCategory = "all";
            renderFilters();
          }
          loadRights();
        }, 260);
      });
    }

    try {
      categories = await window.PortalAPI.getRightsCategories();
    } catch (_) {
      categories = [];
    }

    renderFilters();
    const initialItems = await loadRights();

    if (requestedId) {
      openDetailById(requestedId);
    } else if (requestedTopic && Array.isArray(initialItems)) {
      const hint = LEGACY_TOPIC_TITLE_MAP[requestedTopic];
      if (hint) {
        const match = initialItems.find((item) =>
          item.title.toLowerCase().includes(hint.toLowerCase())
        );
        if (match) renderDetailModal(match);
      }
    }
  }

  async function initLegalAidPage() {
    const grid = document.getElementById("legal-aid-services-grid");
    if (!grid || !window.PortalAPI) return;

    const params = new URLSearchParams(window.location.search);
    const requestedId = params.get("id");

    async function loadServices() {
      renderLoadingState(grid, "Loading free legal-aid programmes from database…");
      try {
        const services = await window.PortalAPI.getLegalAidServices();
        if (!Array.isArray(services) || services.length === 0) {
          grid.innerHTML = `
            <div class="notice-box info" style="grid-column:1 / -1;">
              <p>No legal-aid programme records are currently available.</p>
            </div>
          `;
          return;
        }

        grid.innerHTML = services
          .map(
            (item) => `
            <article class="card ${requestedId && String(item.id) === String(requestedId) ? "card-highlighted" : ""}" id="legal-aid-${esc(item.id)}">
              <span class="result-badge">${esc(item.officialSource)}</span>
              <h3>${esc(item.title)}</h3>
              <p>${esc(item.description)}</p>
              <div class="detail-block" style="margin-bottom:10px;">
                <h4>Available Services</h4>
                <p>${esc(item.availableServices)}</p>
              </div>
              <div class="detail-block" style="margin-bottom:10px;">
                <h4>General Eligibility Overview</h4>
                <p>${esc(item.generalEligibilityInfo)}</p>
              </div>
              <div class="detail-block" style="margin-bottom:16px;">
                <h4>How to Apply</h4>
                <p>${esc(item.applicationGuidance)}</p>
              </div>
              <a href="${esc(item.officialSourceUrl)}" target="_blank" rel="noopener noreferrer" class="btn btn-primary btn-sm" style="margin-top:auto;">
                Visit Official Source ↗
              </a>
            </article>
          `
          )
          .join("");

        if (requestedId) {
          const target = document.getElementById(`legal-aid-${requestedId}`);
          if (target) {
            setTimeout(() => target.scrollIntoView({ behavior: "smooth", block: "center" }), 80);
          }
        }
      } catch (err) {
        renderErrorState(grid, err.message || "Failed to load legal-aid services.", loadServices);
      }
    }

    loadServices();
  }

  async function initResourcesPage() {
    const grid = document.getElementById("resources-grid");
    if (!grid || !window.PortalAPI) return;

    const filterBar = document.getElementById("resources-filter-bar");
    const searchInput = document.getElementById("resources-filter-input");
    const params = new URLSearchParams(window.location.search);
    const requestedId = params.get("id");
    let activeGroup = "all";
    let debounceTimer = null;

    const groups = [
      { id: "all", label: "All Resources" },
      { id: "national", label: "National Authorities" },
      { id: "state", label: "State & District (Karnataka)" },
      { id: "law", label: "Official Portals & Laws" },
      { id: "helpline", label: "Commissions & Helplines" }
    ];

    function classifyGroup(resource) {
      const name = (resource.organisationName || "").toLowerCase();
      if (name.includes("karnataka") || name.includes("kslsa") || name.includes("district")) {
        return "state";
      }
      if (name.includes("nalsa")) return "national";
      if (name.includes("india code") || name.includes("department of justice")) return "law";
      return "helpline";
    }

    function getGroupBadge(groupId) {
      const found = groups.find((g) => g.id === groupId);
      return found ? found.label : "Official Resource";
    }

    function renderFilters() {
      if (!filterBar) return;
      filterBar.innerHTML = groups
        .map(
          (g) => `
          <button type="button" class="filter-pill ${g.id === activeGroup ? "active" : ""}" data-group="${g.id}">
            ${esc(g.label)}
          </button>`
        )
        .join("");

      filterBar.querySelectorAll("[data-group]").forEach((btn) => {
        btn.addEventListener("click", () => {
          activeGroup = btn.getAttribute("data-group");
          renderFilters();
          loadAndRender();
        });
      });
    }

    function renderCards(items) {
      const filtered =
        activeGroup === "all"
          ? items
          : items.filter((r) => classifyGroup(r) === activeGroup);

      if (!filtered.length) {
        grid.innerHTML = `
          <div class="notice-box info" style="grid-column:1 / -1;">
            <p>No official resources matched your filter or search query.</p>
          </div>
        `;
        return;
      }

      grid.innerHTML = filtered
        .map((r) => {
          const groupId = classifyGroup(r);
          const highlighted = requestedId && String(r.id) === String(requestedId);
          const urlLabel = (r.officialWebsiteUrl || "")
            .replace(/^https?:\/\//, "")
            .replace(/\/$/, "");
          const contactItems = [];
          if (r.contactDetails) contactItems.push(`<li><strong>Contact:</strong> ${esc(r.contactDetails)}</li>`);
          if (r.location) contactItems.push(`<li><strong>Location:</strong> ${esc(r.location)}</li>`);

          return `
            <article class="card ${highlighted ? "card-highlighted" : ""}" id="resource-${esc(r.id)}">
              <span class="result-badge">${esc(getGroupBadge(groupId))}</span>
              <h3>${esc(r.organisationName)}</h3>
              <p>${esc(r.description)}</p>
              ${contactItems.length ? `<ul class="contact-list">${contactItems.join("")}</ul>` : ""}
              <span class="verified-tag">✓ Source: ${esc(r.source)}</span>
              <a href="${esc(r.officialWebsiteUrl)}" target="_blank" rel="noopener noreferrer" class="btn btn-primary btn-sm" style="margin-top:auto;">
                Visit ${esc(urlLabel)} ↗
              </a>
            </article>
          `;
        })
        .join("");

      if (requestedId) {
        const target = document.getElementById(`resource-${requestedId}`);
        if (target) {
          setTimeout(() => target.scrollIntoView({ behavior: "smooth", block: "center" }), 80);
        }
      } else if (window.location.hash) {
        const hashId = window.location.hash.slice(1).toLowerCase();
        const match = filtered.find((r) => r.organisationName.toLowerCase().includes(hashId));
        const target = match ? document.getElementById(`resource-${match.id}`) : null;
        if (target) {
          setTimeout(() => target.scrollIntoView({ behavior: "smooth", block: "center" }), 80);
        }
      }
    }

    async function loadAndRender() {
      const keyword = searchInput ? searchInput.value.trim() : "";
      renderLoadingState(grid, "Loading official resources from database…");
      try {
        const items = keyword
          ? await window.PortalAPI.searchResources(keyword)
          : await window.PortalAPI.getResources();
        renderCards(Array.isArray(items) ? items : []);
      } catch (err) {
        renderErrorState(grid, err.message || "Failed to load official resources.", loadAndRender);
      }
    }

    if (searchInput) {
      searchInput.addEventListener("input", () => {
        clearTimeout(debounceTimer);
        debounceTimer = setTimeout(loadAndRender, 260);
      });
    }

    renderFilters();
    loadAndRender();
  }

  async function initFaqPage() {
    const listEl = document.getElementById("faq-accordion-list");
    if (!listEl || !window.PortalAPI) return;

    const filterBar = document.getElementById("faq-filter-bar");
    const searchInput = document.getElementById("faq-filter-input");
    const params = new URLSearchParams(window.location.search);
    const requestedId = params.get("id");
    let activeCat = "all";
    let allFaqs = [];
    let debounceTimer = null;

    function renderFilters(faqs) {
      if (!filterBar) return;
      const distinctCats = Array.from(
        new Set(faqs.map((f) => f.category).filter(Boolean))
      );
      const cats = ["all", ...distinctCats];

      filterBar.innerHTML = cats
        .map(
          (c) => `
          <button type="button" class="filter-pill ${c === activeCat ? "active" : ""}" data-faq-cat="${esc(c)}">
            ${c === "all" ? "All Questions" : esc(c)}
          </button>`
        )
        .join("");

      filterBar.querySelectorAll("[data-faq-cat]").forEach((btn) => {
        btn.addEventListener("click", () => {
          activeCat = btn.getAttribute("data-faq-cat");
          renderFilters(allFaqs);
          loadAndRender();
        });
      });
    }

    function renderList(faqs) {
      const filtered =
        activeCat === "all"
          ? faqs
          : faqs.filter((f) => f.category === activeCat);

      if (filtered.length === 0) {
        listEl.innerHTML = `
          <div class="notice-box info">
            <p>No FAQ items matched your filter. Try clearing the search box or selecting <strong>All Questions</strong>.</p>
          </div>
        `;
        return;
      }

      listEl.innerHTML = filtered
        .map((faq, idx) => {
          const open = requestedId ? String(faq.id) === String(requestedId) : idx === 0;
          return `
            <div class="accordion-item ${open ? "open" : ""}" id="faq-${esc(faq.id)}">
              <button type="button" class="accordion-trigger" aria-expanded="${open}">
                <span>${esc(faq.question)}</span>
                <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2"><polyline points="6 9 12 15 18 9"></polyline></svg>
              </button>
              <div class="accordion-panel">
                <p style="margin:0;">${esc(faq.answer)}</p>
              </div>
            </div>
          `;
        })
        .join("");

      initAccordions(listEl);

      if (requestedId) {
        const target = document.getElementById(`faq-${requestedId}`);
        if (target) {
          setTimeout(() => target.scrollIntoView({ behavior: "smooth", block: "center" }), 80);
        }
      }
    }

    async function loadAndRender() {
      const q = searchInput ? searchInput.value.trim() : "";
      renderLoadingState(listEl, "Loading FAQs from database…");
      try {
        const items = q
          ? await window.PortalAPI.searchFaqs(q)
          : await window.PortalAPI.getFaqs();
        const list = Array.isArray(items) ? items : [];
        if (!q) {
          allFaqs = list;
          renderFilters(allFaqs);
        }
        renderList(list);
      } catch (err) {
        renderErrorState(listEl, err.message || "Failed to load FAQs.", loadAndRender);
      }
    }

    if (searchInput) {
      searchInput.addEventListener("input", () => {
        clearTimeout(debounceTimer);
        debounceTimer = setTimeout(loadAndRender, 260);
      });
    }

    loadAndRender();
  }

  document.addEventListener("DOMContentLoaded", () => {
    initNavigation();
    initBackToTop();
    initGlobalSearchModal();
    initHomePage();
    initRightsPage();
    initLegalAidPage();
    initResourcesPage();
    initFaqPage();
  });
})();
