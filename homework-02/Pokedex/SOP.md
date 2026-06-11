## Same Origin Policy

Prüfen Sie bei den folgenden URL‑Paare, ob sie nach der Same‑Origin Policy (SOP) denselben Origin haben.
Entscheiden Sie jeweils 'Same Origin?' mit Ja/Nein und begründen Sie kurz, welcher Teil der URL die SOP verletzt.

| URL A                                 | URL B                                     | Same Origin? | Begründung                      |
|---------------------------------------|-------------------------------------------|--------------|---------------------------------|
| https://naruto.com	                | https://naruto.com:443                    | Ja           | weil htpps runs on port 442     |
| http://onepiece.com	                | https://onepiece.com                      | nein         | http != https                   |
| https://attackontitan.org	            | https://survey.attackontitan.org          | nein         | other domain                    |
| https://bleach.net:8443	            | https://bleach.net                        | nein         | other port                      |
| https://myheroacademia.de/izuku.html  | https://myheroacademia.de/todoroki.html   | nein         | other domain                    |
| https://studio-ghibli.com	            | https://ghibli.org                        | nein         | other domain                    |
| https://pokemon.com                   | https://shop.pokemon.com                  | nein         | other domain                    |
| https://dragonball.com	            | https://dragonball.com?episode=1          | ja           | same protocoll, domain and port |

