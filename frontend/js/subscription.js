async function loadSubscriptions() {
    const container = document.getElementById("subscription-container");

    try {
        const res = await fetch("http://YOUR-EC2-IP:8080/api/subscriptions");
        const subscriptions = await res.json();

        if (!subscriptions || subscriptions.length === 0) {
            container.innerHTML = "<p>No subscriptions yet</p>";
            return;
        }

        let html = `<h2>Your Subscriptions</h2><div class="song-grid">`;

        subscriptions.forEach(song => {
            html += `
        <div class="song">
          <h3>${song.title}</h3>

          <p><strong>Artist:</strong> ${song.artist}</p>
          <p><strong>Year:</strong> ${song.year}</p>

          <img src="${song.imgUrl}" alt="cover"/>

          <button onclick="unsubscribe('${song.song_key}')">
            Unsubscribe
          </button>
        </div>
      `;
        });

        html += `</div>`;
        container.innerHTML = html;

    } catch (err) {
        container.innerHTML = "<p>Error loading subscriptions</p>";
        console.error(err);
    }
}

async function unsubscribe(songKey) {
    await fetch("http://YOUR-EC2-IP:8080/api/unsubscribe", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ song_key: songKey })
    });

    loadSubscriptions();
}

loadSubscriptions();