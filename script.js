const API = "http://localhost:8080/api/passwords";

async function savePassword() {
  const site = document.getElementById("site").value;
  const username = document.getElementById("username").value;
  const password = document.getElementById("password").value;

  await fetch(API, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ site, username, password })
  });
  loadPasswords();
}

async function loadPasswords() {
  const res = await fetch(API);
  const data = await res.json();
  const table = document.getElementById("passwordTable");
  table.innerHTML = "";
  data.forEach(p => {
    table.innerHTML += `<tr><td>${p.site}</td><td>${p.username}</td><td>${p.password}</td></tr>`;
  });
}

async function generatePassword() {
  const res = await fetch(API + "/generate");
  const pwd = await res.text();
  document.getElementById("password").value = pwd;
}

loadPasswords();

