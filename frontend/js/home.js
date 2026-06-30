/**
 * home.js
 * Handles the search form on index.html:
 *  - basic client-side validation (server validates again - never trust the client alone)
 *  - on submit, saves the criteria and redirects to results.html
 */

const form = document.getElementById("filter-form");
const viewAllBtn = document.getElementById("view-all-btn");

form.addEventListener("submit", (event) => {
  event.preventDefault();
  clearErrors();

  const age = document.getElementById("age").value;
  const income = document.getElementById("income").value;
  const state = document.getElementById("state").value;
  const category = document.getElementById("category").value;

  let valid = true;

  if (age === "" || Number(age) < 0) {
    showError("age-error", "Please enter a valid age");
    valid = false;
  }
  if (income === "" || Number(income) < 0) {
    showError("income-error", "Please enter a valid income");
    valid = false;
  }
  if (!valid) return;

  // Build the criteria object exactly matching FilterRequestDTO on the backend
  const criteria = {
    age: Number(age),
    income: Number(income),
    state: state || null,
    category: category || null,
  };

  // Pass data to results.html via sessionStorage (simple, no backend session needed)
  sessionStorage.setItem("filterCriteria", JSON.stringify(criteria));
  sessionStorage.setItem("mode", "filter");
  window.location.href = "results.html";
});

viewAllBtn.addEventListener("click", () => {
  sessionStorage.setItem("mode", "all");
  window.location.href = "results.html";
});

function showError(id, message) {
  document.getElementById(id).textContent = message;
}

function clearErrors() {
  document.getElementById("age-error").textContent = "";
  document.getElementById("income-error").textContent = "";
}