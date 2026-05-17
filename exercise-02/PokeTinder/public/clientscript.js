function pokeVote(path, pokenumber) {
    fetch(path, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ pokemon: pokenumber })
    })
        .then(r => r.text())
        .then(html => {
            document.getElementById('content').innerHTML = html;
        });
}
