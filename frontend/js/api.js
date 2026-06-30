/**
 * api.js
 * Centralizes every call to the Spring Boot backend so the rest of the
 * frontend never has to know about URLs, fetch(), or error-handling details.
 * Change BASE_URL here once if you deploy the backend elsewhere.
 */

const API_BASE_URL = "http://localhost:8081/api";

/**
 * Small wrapper around fetch() that:
 *  - parses JSON
 *  - throws a readable Error if the server responded with an error status
 */
async function request(path, options = {}) {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    headers: { "Content-Type": "application/json" },
    ...options,
  });

  const data = await response.json().catch(() => null);

  if (!response.ok) {
    const message = (data && data.message) || `Request failed (${response.status})`;
    throw new Error(message);
  }

  return data;
}

const SchemeAPI = {
  // GET /api/schemes
  getAll: () => request("/schemes"),

  // GET /api/schemes/{id}
  getById: (id) => request(`/schemes/${id}`),

  // POST /api/schemes/filter
  filter: (criteria) =>
    request("/schemes/filter", {
      method: "POST",
      body: JSON.stringify(criteria),
    }),
};

const UserAPI = {
  // POST /api/users (optional)
  create: (user) =>
    request("/users", {
      method: "POST",
      body: JSON.stringify(user),
    }),
};
