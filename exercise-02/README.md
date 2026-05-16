# Übung 2: Eclipse Vert.x

Willkommen zur zweiten Übung! Denken Sie daran, dass dieses Übungsblatt dafür da ist, dass Sie die Inhalte der Vorlesung vertiefen und erlernen. Wir helfen Ihnen gerne bei Fragen!

**Déjà vu?** Wir programmieren heute den Express-Server "Poké-Tinder" aus PI1 mit Vert.x und Java nach. Gleiche Aufgabe, anderes Framework und andere Programmiersprache.

## Aufgabe 1: Poké-Tinder

Ziel dieser Aufgabe ist es einen Webserver für eine Pokémon-Tinder Webanwendung zu erstellen. Die Webseite soll es erlauben zufällige Pokémon zu bewerten (Like und Dislike). Sie finden ein Webserver-Projekt im Ordner `PokeTinder`. Öffnen Sie das Projekt, indem Sie den Workspace `PokeTinder.code-workspace` öffnen. Bauen Sie das Projekt (`just build`) und starten Sie den Webserver (`just serve`).

Rufen Sie [Poké-Tinder](http://127.0.0.1:8888) in Ihrem Browser auf, um zu überprüfen, ob Ihr Webserver erfolgreich läuft. Die Benutzeroberfläche sollte angezeigt werden, allerdings funktionieren die meisten Aktionen noch nicht, da die entsprechenden Routen im Webserver noch fehlen.


### Bewertungsfunktionen
Als erstes kümmern wir uns darum, dass wir zufällige Pokémon angezeigt bekommen und diese mit Like (👍) und Dislike (👎) bewerten können. Implementieren Sie dazu folgende Routen:

`GET /`
: Aktuell gibt diese Route immer das gleiche Pokémon zurück. Passen Sie die Route an, sodass es ein zufälliges Pokémon der ersten Generation [0, 151] zum Bewerten zurück gibt.

`POST /like`
: Erhöhen Sie den like-Zähler des Pokémon um eins. Zeigen Sie den Text *"Das Pokémon #[Nummer] ist glücklich! 😄"* und einen Link zur Startseite an.

`POST /dislike`
: Erhöhen Sie den dislike-Zähler des Pokémon um eins. Zeigen Sie den Text *"Das Pokémon #[Nummer] ist traurig! 😞"* und einen Link zur Startseite an.

**Erweiterung:** Lagern Sie das Auswürfeln des nächsten Pokémon und das Erstellen vom HTML-Code in der Variablen content (`GET /`) in eine eigene Funktion aus. Diese Funktion soll anschließend auch in `POST /like` und `POST /dislike` verwendet werden, damit nach jedem Like/Dislike sofort das nächste Pokémon-Voting angezeigt wird.

### Highscore
Als nächstes möchten wir die beliebtesten Pokémon ausgeben. Dazu erstellen wir zwei Routen. Eine Route zeigt die Liste als HTML-Webseite an und die andere kann verwendet werden, um die beliebtesten Pokémon im JSON-Format auszulesen (z.B. zum Auslesen aus anderen Anwendungen wie einer Smartphone-App).

`GET /highscore`
: Gibt eine HTML-Webseite mit den beliebtesten Pokémon zurück. Die Beliebtheit errechnet sich aus `like - dislike`. Sortieren Sie die Liste, dass das beliebteste Pokémon oben steht. Pokémon ohne Likes und Dislikes brauchen nicht dargestellt werden. Wenn Sie möchten, können Sie neben dem Bild des Pokémon zusätzlich dessen Beliebtheitswert und Pokémon-ID anzeigen.

`GET /api/highscore`
: Geben Sie eine Liste als JSON mit den beliebtesten Pokémon aus. Die Pokémon sollen eine Pokémon-ID, Ihren Beliebtheitswert (wie in `GET /highscore`) und eine URL zum Bild des Pokémon enthalten.
