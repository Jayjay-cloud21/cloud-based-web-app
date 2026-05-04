async function handleLogin(event) {
    event.preventDefault();

    const email = document.querySelector('[name="email"]').value;
    const password = document.querySelector('[name="password"]').value;

    const errorBox = document.getElementById("error");
    errorBox.innerText = "";

    try {
        const res = await fetch("http://YOUR-EC2-IP:8080/api/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ email, password })
        });

        if (!res.ok) {
            errorBox.innerText = "Invalid login";
            return;
        }

        const data = await res.json();

        // store user locally (replacement for session)
        localStorage.setItem("username", data.username);
        localStorage.setItem("userId", data.userId);

        // redirect to home
        window.location.href = "index.html";

    } catch (err) {
        console.error(err);
        errorBox.innerText = "Login failed";
    }
}