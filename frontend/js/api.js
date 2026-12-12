/**
 * Legal Aid & Rights Awareness Portal - Backend REST API Client
 * --------------------------------------------------------------
 * Centralizes API base URL configuration, HTTP request handling,
 * structured error parsing, and safe HTML escaping utilities.
 */
window.PortalAPI = (function () {
  function resolveApiBaseUrl() {
    if (window.PORTAL_API_BASE_URL) {
      return String(window.PORTAL_API_BASE_URL).replace(/\/+$/, "");
    }
    const meta = document.querySelector('meta[name="api-base-url"]');
    if (meta && meta.content && meta.content.trim()) {
      return meta.content.trim().replace(/\/+$/, "");
    }
    if (window.location.port === "8080") {
      return "/api";
    }
    const host =
      window.location.hostname === "127.0.0.1" ? "127.0.0.1" : "localhost";
    return `http://${host}:8080/api`;
  }

  let API_BASE_URL = resolveApiBaseUrl();

  function getAlternateBaseUrl(currentBase) {
    if (currentBase.startsWith("http://127.0.0.1:8080/")) {
      return currentBase.replace("http://127.0.0.1:8080/", "http://localhost:8080/");
    }
    if (currentBase.startsWith("http://localhost:8080/")) {
      return currentBase.replace("http://localhost:8080/", "http://127.0.0.1:8080/");
    }
    return null;
  }

  function escapeHtml(str) {
    return String(str == null ? "" : str)
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;")
      .replace(/'/g, "&#39;");
  }

  async function request(path, options = {}) {
    const headers = {
      Accept: "application/json",
      ...(options.headers || {})
    };

    let response;
    try {
      response = await fetch(`${API_BASE_URL}${path}`, { ...options, headers });
    } catch (networkErr) {
      const altBase = getAlternateBaseUrl(API_BASE_URL);
      if (altBase) {
        try {
          response = await fetch(`${altBase}${path}`, { ...options, headers });
          API_BASE_URL = altBase;
        } catch (_) {
          response = null;
        }
      }
      if (!response) {
        const err = new Error(
          `Unable to reach the backend server (${API_BASE_URL}). Please ensure the Spring Boot API is running on port 8080.`
        );
        err.isNetworkError = true;
        err.cause = networkErr;
        throw err;
      }
    }

    let payload = null;
    const contentType = response.headers.get("content-type") || "";
    if (contentType.includes("application/json")) {
      try {
        payload = await response.json();
      } catch (_) {
        payload = null;
      }
    }

    if (!response.ok) {
      const msg =
        (payload && payload.message) ||
        `Request failed with status ${response.status} (${response.statusText || "Error"}).`;
      const err = new Error(msg);
      err.status = response.status;
      err.payload = payload;
      throw err;
    }

    return payload;
  }

  function mapPageIdentifierToHref(pageIdentifier, id) {
    const idSuffix = id != null ? `?id=${encodeURIComponent(id)}` : "";
    switch (pageIdentifier) {
      case "know-your-rights":
        return `rights.html${idSuffix}`;
      case "free-legal-aid":
        return `legal-aid.html${idSuffix}`;
      case "contact-resources":
        return `resources.html${idSuffix}`;
      case "faq":
        return `faq.html${idSuffix}`;
      case "home":
      default:
        return "index.html";
    }
  }

  return {
    getApiBaseUrl: () => API_BASE_URL,
    escapeHtml,
    mapPageIdentifierToHref,

    checkHealth: () => request("/health"),

    // Legal Rights
    getRights: () => request("/rights"),
    getRightById: (id) => request(`/rights/${encodeURIComponent(id)}`),
    getRightsCategories: () => request("/rights/categories"),
    getRightsByCategory: (category) =>
      request(`/rights/category/${encodeURIComponent(category)}`),
    searchRights: (keyword) =>
      request(`/rights/search?keyword=${encodeURIComponent(keyword)}`),

    // Free Legal Aid
    getLegalAidServices: () => request("/legal-aid"),
    getLegalAidById: (id) => request(`/legal-aid/${encodeURIComponent(id)}`),

    // Official Resources
    getResources: () => request("/resources"),
    getResourceById: (id) => request(`/resources/${encodeURIComponent(id)}`),
    searchResources: (keyword) =>
      request(`/resources/search?keyword=${encodeURIComponent(keyword)}`),

    // FAQs
    getFaqs: () => request("/faqs"),
    getFaqById: (id) => request(`/faqs/${encodeURIComponent(id)}`),
    searchFaqs: (keyword) =>
      request(`/faqs/search?keyword=${encodeURIComponent(keyword)}`),

    // Global Search
    searchPortal: (query) =>
      request(`/search?q=${encodeURIComponent(query)}`),

    // Chatbot Assistant
    sendChatbotMessage: (message) =>
      request("/chatbot/message", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ message })
      })
  };
})();
