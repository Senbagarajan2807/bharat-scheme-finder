/**
 * details.js
 * Reads ?id=... from the URL, fetches that single scheme from the backend,
 * and renders its full details.
 */

const container = document.getElementById("detail-container");

function getSchemeIdFromUrl() {
  const params = new URLSearchParams(window.location.search);
  return params.get("id");
}

async function loadDetails() {
  const id = getSchemeIdFromUrl();

  if (!id) {
    container.innerHTML = `<div class="error-state">No scheme selected. Go back and pick one from the results list.</div>`;
    return;
  }

  try {
    const scheme = await SchemeAPI.getById(id);
    render(scheme);
  } catch (err) {
    container.innerHTML = `<div class="error-state">Couldn't load this scheme: ${escapeHtml(err.message)}</div>`;
  }
}

function render(scheme) {
  container.innerHTML = `
    <div class="detail-card">
      <span class="tag">${escapeHtml(scheme.category || "General")}</span>
      <h2>${escapeHtml(scheme.name)}</h2>
      <p>${escapeHtml(scheme.description || "")}</p>

      <div class="criteria-grid">
        <div class="criteria-item">
          <div class="label">State</div>
          <div class="value">${escapeHtml(scheme.state || "All India")}</div>
        </div>
        <div class="criteria-item">
          <div class="label">Age range</div>
          <div class="value">${scheme.minAge ?? "—"} – ${scheme.maxAge ?? "—"} yrs</div>
        </div>
        <div class="criteria-item">
          <div class="label">Max income</div>
          <div class="value">₹${scheme.maxIncome != null ? Number(scheme.maxIncome).toLocaleString("en-IN") : "No limit"}</div>
        </div>
        <div class="criteria-item">
          <div class="label">Category</div>
          <div class="value">${escapeHtml(scheme.category || "General")}</div>
        </div>
      </div>

      <div class="eligibility-box">
        <h4>Eligibility criteria</h4>
        <p>${escapeHtml(scheme.eligibilityCriteria || "Not specified.")}</p>
      </div>
    </div>
  `;
}

function escapeHtml(str) {
  const div = document.createElement("div");
  div.textContent = str ?? "";
  return div.innerHTML;
}

loadDetails();
