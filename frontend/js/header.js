function loadHeader() {
    const username = localStorage.getItem("username") || "User";

    document.getElementById("header").innerHTML = `
    <div class="top-bar">
      <span>Welcome, ${username}</span>
      <a href="#" onclick="logout()">Logout</a>
    </div>
  `;
}

function logout() {
    localStorage.removeItem("username");
    window.location.href = "index.html";
}

loadHeader();