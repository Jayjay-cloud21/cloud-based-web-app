async function handleRegister(event) {
    event.preventDefault();

    const email = document.querySelector('[name="email"]').value;
    const username = document.querySelector('[name="username"]').value;
    const password = document.querySelector('[name="password"]').value;

    const errorBox = document.getElementById("error");
    errorBox.innerText = "";

    try {
        const res = await fetch("http://YOUR-EC2-IP:8080/api/register", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                email,
                username,
                password
            })
        });

        if (!res.ok) {
            errorBox.innerText = "Registration failed";
            return;
        }

        alert("Registration successful!");

        // redirect to login page
        window.location.href = "login.html";

    } catch (error) {
        console.error(error);
        errorBox.innerText = "Error registering user";
    }
}