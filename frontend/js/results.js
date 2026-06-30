/**
 * results.js
 * Reads the mode/criteria saved by home.js, calls the right API endpoint,
 * and renders the scheme cards. Clicking a card goes to details.html?id=...
 */

const container = document.getElementById("results-container");
const metaEl = document.getElementById("results-meta");
const titleEl = document.getElementById("page-title");

async function loadResults() {
  const mode = sessionStorage.getItem("mode") || "all";

  try {
    let schemes;

    if (mode === "filter") {
      const criteria = JSON.parse(sessionStorage.getItem("filterCriteria") || "{}");
      schemes = await SchemeAPI.filter(criteria);
      titleEl.textContent = "Schemes you may be eligible for";
      metaEl.textContent = summarizeCriteria(criteria);
    } else {
      schemes = await SchemeAPI.getAll();
      titleEl.textContent = "All available schemes";
      metaEl.textContent = `${schemes.length} scheme(s) found`;
    }

    renderSchemes(schemes);
  } catch (err) {
    container.innerHTML = `<div class="error-state">Couldn't load schemes: ${escapeHtml(err.message)}. Make sure the backend is running on port 8080.</div>`;
  }
}

function summarizeCriteria(c) {
  const parts = [`Age ${c.age}`, `Income ₹${Number(c.income).toLocaleString("en-IN")}`];
  if (c.state) parts.push(c.state);
  if (c.category) parts.push(c.category);
  return parts.join(" · ");
}

function renderSchemes(schemes) {
  if (!schemes || schemes.length === 0) {
    container.innerHTML = `
      <div class="empty-state">
        <strong>No matching schemes found.</strong><br/>
        Try widening your search — leave state or category blank.
      </div>`;
    return;
  }

  const list = document.createElement("div");
  list.className = "scheme-list";

  schemes.forEach((scheme) => {
    const card = document.createElement("a");
    card.className = "scheme-card";
    card.href = `details.html?id=${scheme.id}`;

    card.innerHTML = `
      <div class="top-row">
        <h3>${escapeHtml(scheme.name)}</h3>
        <span class="tag">${escapeHtml(scheme.category || "General")}</span>
      </div>
      <p class="desc">${escapeHtml(scheme.description || "")}</p>
      <div class="meta-row">
        <span>📍 ${escapeHtml(scheme.state || "All India")}</span>
        <span>🎂 Age ${scheme.minAge ?? "—"}–${scheme.maxAge ?? "—"}</span>
        <span>💰 Income up to ₹${scheme.maxIncome != null ? Number(scheme.maxIncome).toLocaleString("en-IN") : "—"}</span>
      </div>
    `;
    list.appendChild(card);
  });

  container.innerHTML = "";
  container.appendChild(list);
}

// Basic HTML-escaping to avoid injecting raw text as markup
function escapeHtml(str) {
  const div = document.createElement("div");
  div.textContent = str ?? "";
  return div.innerHTML;
}

loadResults();
