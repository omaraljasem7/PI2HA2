# Hausübung 2: Vert.x Webserver und REST

Die zweite Hausübung prüft Ihr Verständnis und Ihre praktischen Fähigkeiten, einen Webserver mit REST‑API zu entwickeln. Laden Sie Ihr Vert.x‑Projekt und die bearbeitete README‑Datei als ZIP‑Datei in Moodle hoch.


## Pokédex Webserver

Implementieren Sie einen einfachen Webserver für einen Pokédex, der Informationen zu Pokémon bereitstellt und verschiedene HTTP‑Routen bedient. Im Ordner `Pokedex` finden Sie ein vorbereitetes Vert.x‑Projekt. Öffnen Sie den Workspace `Pokedex.code-workspace`. Das Projekt enthält bereits Datensätze zu den ersten 251 Pokémon.

Ergänzen Sie im Projekt die folgenden HTTP‑Routen (oder vervollständigen Sie vorhandene Handler), sodass der Server korrekt antwortet:
- `GET /pokedex`: Zeigt eine Webseite mit Bildern und Namen der ersten 251 Pokémon an (als Liste oder Tabelle). Die Bilder der Pokémon sind bereits im Ordner `public` vorhanden, müssen jedoch noch per `StaticHandler` ausgeliefert werden.
- `GET /pokedex/:id`: Soll eine Webseite mit einer Detailansicht des Pokémon mit der ID `id` zurückgeben. Beispiel: `GET /pokedex/151` soll den Namen, das Bild und den Beschreibungstext von Mew ausgeben. Achten Sie auf eine korrekte Fehlerbehandlung, wenn keine gültige Pokémon‑ID im Bereich [1, 251] ausgewählt wurde

*Hinweis:* Sie dürfen die Webseiten gerne mit CSS optisch ansprechend gestalten. Der Fokus liegt jedoch auf dem Backend.


## Pokédex REST API

Implementieren Sie eine einfache REST-API für den Pokédex.

### GET, PUT und PATCH
Implementieren Sie folgende Routen einer REST API. Die Felder der JSON-Objekte sollen identisch lauten wie die Felder im Java-Record.

- `GET /api/v1/pokemon`: Gibt ein JSON-Array mit allen Pokémon zurück.
- `GET /api/v1/pokemon/:id`: Gibt ein JSON-Objekt zu dem Pokémon mit der Nummer `id` zurück.
- `PUT /api/v1/pokemon/:id`: Aktualisiert vollständig den Datensatz zu Pokémon `id`. Die Anfrage muss einen kompletten Datensatz enthalten.
- `PATCH /api/v1/pokemon/:id`: Aktualisiert teilweise den Datensatz zu Pokémon `id`. Die Anfrage muss nicht alle Felder des Pokémon erhalten. Nicht übergebene Felder behalten ihren vorherigen Wert

Achten Sie auf die korrekten Statuscodes der HTTP-Antworten. Insbesondere für die Statuscodes 200, 400 und 404.

Testen Sie Ihre Methoden, indem Sie passende Anfragen mit cURL (Konsole) oder [HTTPie](https://httpie.io) (GUI) stellen.
Sie können cURL z.B. (siehe PI1) in einer Shell im Container nutzen: `podman run --rm -ti docker.io/alpine/curl:8.14.1 sh`

### Filter

Implementieren Sie eine Filterfunktion für die vorhandene Route `GET /api/v1/pokemon`. Nutzen Sie den Query‑Parameter `type`, um Pokémon über die URL nach ihrem Typ zu filtern. Zum Beispiel soll die Anfrage `GET /api/v1/pokemon?type=poison` ein JSON‑Array aller Gift‑Pokémon zurückgeben. Unbekannte Typen geben eine leere Liste zurück (Statuscode 200).

Sie können den Query-Parameter mithilfe von
```
String typeQuery = context.queryParam("type");
```
aus der URL auslesen. Machen Sie die Filterung am Besten fall‑insensitiv (z.B. durch `.toLowerCase()`).


## Same Origin Policy

Prüfen Sie bei den folgenden URL‑Paare, ob sie nach der Same‑Origin Policy (SOP) denselben Origin haben.
Entscheiden Sie jeweils 'Same Origin?' mit Ja/Nein und begründen Sie kurz, welcher Teil der URL die SOP verletzt.

| URL A                                 | URL B                                     | Same Origin? | Begründung |
|---------------------------------------|-------------------------------------------|--------------|------------|
| https://naruto.com	                | https://naruto.com:443                    |              |            |
| http://onepiece.com	                | https://onepiece.com                      |              |            |
| https://attackontitan.org	            | https://survey.attackontitan.org          |              |            |
| https://bleach.net:8443	            | https://bleach.net                        |              |            |
| https://myheroacademia.de/izuku.html  | https://myheroacademia.de/todoroki.html   |              |            |
| https://studio-ghibli.com	            | https://ghibli.org                        |              |            |
| https://pokemon.com                   | https://shop.pokemon.com                  |              |            |
| https://dragonball.com	            | https://dragonball.com?episode=1          |              |            |


## Cross-Origin Resource Sharing

Öffnen Sie die Datei [fetchclient.html](./fetchclient.html) in diesem Hausübungs-Verzeichnis in einem Browser.
Versuchen Sie auf die Ressourcen Ihrer API zuzugreifen. Achten Sie dabei auf den korrekten Port.
Der Zugriff sollte wegen der Same Origin Policy (SOP) verweigert werden (s. Konsole im Browser).

1. Warum kann man mit den API-Testwerkzeugen wie cURL und [HTTPie](https://httpie.io) unabhängig von der SOP und den CORS-Einstellungen auf alle Webseiten zugreifen? Ist dies ein Sicherheitsrisiko beim Surfen im Internet? Begründen Sie Ihre Antwort.
2. Ermöglichen Sie Cross‑Origin‑Zugriff auf Ihrem Server: Alle `GET`‑Routen des Webservers und der REST‑API sollen von beliebigen Origins lesbar sein. Die `PUT`‑ und `PATCH`‑Routen sollen nicht lesbar sein.
