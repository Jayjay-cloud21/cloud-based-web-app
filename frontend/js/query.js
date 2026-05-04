async function handleQuery(event) {
    event.preventDefault();

    const title = document.querySelector('[name="title"]').value;
    const artist = document.querySelector('[name="artist"]').value;
    const album = document.querySelector('[name="album"]').value;
    const year = document.querySelector('[name="year"]').value;

    const url = `http://YOUR-EC2-IP:8080/api/query?title=${title}&artist=${artist}&album=${album}&year=${year}`;
    try {
        const res = await fetch(url);
        const results = await res.json();

        const container = document.getElementById("results-container");

        if (!results || results.length === 0) {
            container.innerHTML = "<p>No results found</p>";
            return;
        }

        let html = `<h2>Results</h2><div class="song-grid">`;

        results.forEach(song => {
            html += `
          <div class="song">
            <h3>${song.title}</h3>
            <p><strong>Artist:</strong> ${song.artist}</p>
            <p><strong>Album:</strong> ${song.album}</p>
            <p><strong>Year:</strong> ${song.year}</p>
            <img src="${song.img_url}" />
    
            <button onclick="subscribe('${song.title}','${song.artist}','${song.album}','${song.year}','${song.img_url}')">
              Subscribe
            </button>
          </div>
        `;
        });

        html += `</div>`;
        container.innerHTML = html;
    } catch (error) {
        console.error(error);
        container.innerHTML = "<p style='color:red;'>Failed to load results</p>";
    }

    async function subscribe(title, artist, album, year, img_url) {
        try {
            const res = await fetch("http://YOUR-EC2-IP:8080/api/subscribe", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    title,
                    artist,
                    album,
                    year,
                    img_url
                })
            });

            if (!res.ok) {
                throw new Error("Subscribe failed");
            }

            alert("Subscribed successfully!");

            if (typeof loadSubscriptions === "function") {
                loadSubscriptions();
            }

        } catch (error) {
            console.error(error);
            alert("Failed to subscribe");
        }
    }
}