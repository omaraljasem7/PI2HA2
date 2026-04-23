# Übung 1: Kommandozeile und git

Willkommen zur ersten Übung! Denken Sie daran, dass dieses Übungsblatt dafür da ist, dass Sie die Inhalte der Vorlesung vertiefen und erlernen. Wir helfen Ihnen gerne bei Fragen!



## Aufgabe 1: Tooling

Bitte installieren Sie die folgenden Programme:

- Just ([Installationsanleitung](https://github.com/MartinWeigel/Toolchain?tab=readme-ov-file#just))
- Podman ([Installationsanleitung](https://github.com/MartinWeigel/Toolchain?tab=readme-ov-file#podman))
- Editor/IDE: Empfohlen wird VSCodium oder VSCode ([Installationsanleitung](https://github.com/MartinWeigel/Toolchain?tab=readme-ov-file#vscodium-optional))
- Git ([Installationsanleitung](https://git-scm.com/install/windows))

Starten Sie nach der Installation von git ein neues Terminal und klonen Sie das Übungs-Repository:

```
git clone https://git.thm.de/praktische-informatik-2/exercises-sose-2026.git
```

Öffnen Sie im Anschluss die Datei *exercise-01/README.md* von Ihrer Festplatte im Editor.



## Aufgabe 2: Pokémon Shell-Adventure

Als nächstes lernen wir mit Dateien und Verzeichnissen innerhalb einer UNIX-Shell umzugehen. Starten Sie dazu folgenden Container, der bereits mehrere Dateien und Verzeichnisse beinhaltet:

```
podman run --rm -ti --hostname Piepi git-registry.thm.de/praktische-informatik-2/registry/exercise-01:latest
```

### Reisevorbereitung
Jede Reise braucht eine gute Planung. Bevor es losgeht...

1. Finden Sie heraus in welchem Verzeichnis Sie sich nach dem Start befinden.
2. Wie lautet der Benutzername?
3. Welchen Namen hat der Computer?


### Die Reise beginnt...
Wir ziehen durch die Kanto-Region, um unseren Pokédex zu füllen...

1. Welche Unterverzeichnisse befinden sich im aktuellen Ordner?
2. Wechseln Sie in das Verzeichnis *Route-2*.
3. Welche Dateien befinden sich in dem Verzeichnis?
4. Lassen Sie sich den Dateiinhalt der Datei [Raupy](https://www.pokemon.com/de/pokedex/raupy).md ausgeben.
5. Gehen Sie zurück in den Startordner. Explorieren Sie alle Verzeichnisse und Unterverzeichnisse. Suchen Sie die Datei mit dem Namen [Mew](https://www.pokemon.com/de/pokedex/mew).md und lassen Sie sich den Inhalt ausgeben.

**Tipp:** Einen schnellen Überblick über alle Unterverzeichnisse und deren Dateien erhalten Sie mit: `tree`. Verwenden Sie ansonsten die Befehle aus der Vorlesung.


### Team-Building und Level-Up
Bevor es zum finalen Kamp kommen kann, müssen wir ein starkes Team aufbauen...

<img src="images/004.png" width="100px" alt="Glumanda">
<img src="images/012.png" width="100px" alt="Smettbo">
<img src="images/151.png" width="100px" alt="Mew">
<img src="images/150.png" width="100px" alt="Mewtu">
<img src="images/137.png" width="100px" alt="Porygon">

- Erstellen Sie einen neuen Ordner *Team* im Startordner (*Kanto*)
- Prof. Weigel schenkt Ihnen einen Starter (in-game). Wählen Sie: [Bisasam](https://www.pokemon.com/de/pokedex/bisasam), [Glumanda](https://www.pokemon.com/de/pokedex/glumanda) oder [Schiggy](https://www.pokemon.com/de/pokedex/schiggy), indem Sie eine passende Markdown-Datei anlegen.
- Geben Sie ihrem Starter einen Spitznamen, indem Sie den Namen als Inhalt in die Datei schreiben.
- Verschieben Sie [Raupy](https://www.pokemon.com/de/pokedex/raupy).md und [Mew](https://www.pokemon.com/de/pokedex/mew).md in den Team-Ordner.
- Erstellen Sie eine Kopie von [Mew](https://www.pokemon.com/de/pokedex/mew).md mit dem Namen [Mewtu](https://www.pokemon.com/de/pokedex/mewtu).md.
- Laden Sie sich mit `curl` die Datei `https://www.pokemon.com/static-assets/content-assets/cms2/img/pokedex/full/137.png` herunter und nennen Sie diese in [Porygon](https://www.pokemon.com/de/pokedex/porygon).png um.
- Entwickeln Sie [Raupy](https://www.pokemon.com/de/pokedex/raupy).md erst zu [Safcon](https://www.pokemon.com/de/pokedex/safcon).md und dann zu [Smettbo](https://www.pokemon.com/de/pokedex/smettbo).md weiter, indem Sie die Datei entsprechend umbenennen.


### Top-4
Sie sind jetzt bereit es mit den vier besten Trainern der Kommandozeilenwelt aufzunehmen...

<img src="images/Lorelei.png">
<img src="images/Bruno.png">
<img src="images/Agathe.png">
<img src="images/Siegfried.png">

- Betreten Sie den Ordner *Indigo-Plateau*.
- Schauen Sie sich mit `ls *.png` die mächtigen Top-4 Trainerdateien an.
- Erstellen Sie einen Ordner *Trash*.
- Verschieben Sie *Lorelei.png*, *Bruno.png* und *Agathe.png* in den Trash-Ordner.
- Der letzte Kampf beginnt: Löschen Sie *Siegfried.png* vom Dateisystem.
- Doch nicht. Überraschung! Ein weiterer Kampf! Der Rivale taucht auf und fordert Sie auf zum ultimativen Match. Zeit für ein Duell! Wenn Sie sich den Inhalt von *Rivale.txt* ausgeben lassen, verhöhnt dieser Sie und ist auf dem Weg das Duell zu gewinnen. Es gibt nur einen Weg: Sie müssen ihn in das [Reich der Schatten](https://yugioh.fandom.com/de/wiki/Reich_der_Schatten) verbannen. An diesem Ort verschwindet alles, was dort hin geschrieben wird. Geben Sie erneut den Inhalt von *Rivale.txt* aus und leiten Sie die Ausgabe mit `>` nach `/dev/null` um.
- <abbr title="Good Game!">GG!</abbr> Sie haben gewonnen! Game Over.


### [NEW GAME+] Ein wahrer Champion

...der Kommandozeile muss auch den `tar`-Befehl nutzen können. Dieser Befehl ist nicht einfach und führt regelmäßig Menschen in die Verzweiflung (siehe [xkcd Comic](https://xkcd.com/1168/)). Versuchen Sie sich die notwendigen Optionen mittels `--help` beizubringen.

- Gönnen Sie Ihrem Team eine Pause, indem Sie alle Pokémon im Ordner *Team* in eine Datei *pokeball.tar.gz* packen und komprimieren.
- Prüfen Sie, ob es dem Team im Pokéball gut geht, indem Sie sich den Inhalt des Archivs anzeigen lassen (ohne es zu entpacken).
- Entpacken Sie das Archiv im Anschluss in einen Ordner *Strandurlaub*, um mit Ihren Pokémon eine Füllerepisode am Strand zu verbringen, bevor es mit der Aufgaben-Serie weitergeht.



## Aufgabe 3: Cheating the Shell

Das war anstrengend und langwierig! Wir können uns das Spiel aber etwas einfacher machen, indem wir mehrere Befehle als Stapelverarbeitung nacheinander ausführen lassen. Öffnen Sie *PI2-Exercises.code-workspace*. Im Explorer finden unter *exercise-01/cheatcodes* eine Datei *winner-winner-chicken-dinner.sh*. Öffnen Sie diese und erfüllen Sie die TODOs in der Datei. Öffnen Sie danach ein integriertes Terminal im VS Code Workspace und starten Sie einen Container mit:

```
podman run --rm -ti -v ./exercise-01/cheatcodes:/cheatcodes:Z git-registry.thm.de/praktische-informatik-2/registry/exercise-01:latest
```

Der Befehl bindet die Cheatcodes in den startenden Container ein. Da unsere Container beim Starten immer neu aus einem Image erstellt werden, befinden Sie sich erneut am Anfang des Spiels. Führen Sie den Cheat mit `sh /cheatcodes/winner-winner-chicken-dinner.sh` im Container aus. Hat alles geklappt? Prüfen Sie den *Team* und *Indigo-Plateau* Ordner.

*Fehler beim Ausführen?* Unter Windows müssen die Zeilenenden auf `LF` statt `CRLF` eingestellt sein. Die Umstellung erfolgt in der Statusleiste von VS Codium/Code.



## Aufgabe 4: THM GitLab

Die THM betreibt einen eigenen [GitLab-Server](https://git.thm.de). Auf diesem können Sie eigene git-Repositories erstellen und verwalten. Zum Beispiel zur Aufbewahrung Ihrer Hausübungen zu Backup- und Kollaborationszwecken.

- Besuchen Sie den [GitLab-Server](https://git.thm.de) im Browser und loggen Sie sich mit Ihrem THM-Account ein.
- Erstellen Sie ein neues *privates* Projekt (z.B. *PI2-Exercise-01*)
- Klonen Sie das Repository durch `git clone https://git.thm.de/...` im Terminal. Achten                     Sie darauf die richtige URL für das Repository zu verwenden. Sollten Sie nach einem Nutzernamen und Passwort gefragt werden, geben Sie erneut Ihren THM-Login ein. Sollten Sie nicht nach einem Nutzernamen gefragt werden, schreiben Sie Ihn wie folgt in die URL: `git clone https://USERNAME@git.thm.de/...`
- Kopieren Sie die Cheatdatei aus der letzten Aufgabe in das Repository. Fügen Sie die Datei mit `git add` hinzu und committen Sie die Datei.
- Pushen Sie den Stand Ihrer Versionsdatenbank auf den Server: `git push`.
- Prüfen Sie im Browser, ob die Datei im GitLab-Repository angekommen ist.
- Geben Sie Ihrem Übungsgruppen-Team Zugriff auf das Repository (Seitenleiste: *Manage → Members → Invite*, Rolle: Developer). Sollten Sie kein HÜ-Team haben, bilden Sie ein Team mit Ihren Sitznachbarn.
- Klonen Sie das Repository Ihres Teamspartners. Ändern Sie die Datei und fügen Sie eine weitere Datei hinzu. Pushen Sie die Änderung und lassen Sie Ihren Teampartner die Änderungen pullen.

Das war es mit den Übungen! Spielen Sie gerne noch etwas mit dem Repository herum, um mehr Erfahrung mit Git zu sammeln. Versuchen Sie z.B. einmal, zeitgleich die gleiche Datei zu bearbeiten, um einen Merge-Konflikt zu provozieren. Übung macht den Pokémon/PI2-Meister!
