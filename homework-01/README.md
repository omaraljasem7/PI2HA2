# Hausübung 1: Betriebssysteme

Die erste Hausübung prüft Ihr Verständnis von Betriebssystemen. Bearbeiten Sie die Aufgaben und laden Sie
Ihre Lösung in Moodle hoch. Für die Abgabe müssen Sie in einer Hausübungsgruppe eingetragen sein. Schreiben
Sie Ihre Lösungen in eine Markdown-Datei und laden Sie diese hoch. Um zusätzlich Erfahrung mit Git zu
sammeln, empfiehlt es sich, die Lösung in einem Git-Repository zu verwalten.

**Achtung:** Wie in der Vorlesung angekündigt, reicht es nicht aus, die richtige Lösung
abzugeben (siehe Pākiki). Sie müssen den Lösungsweg verstehen und auch andere Aufgaben des gleichen Typs
lösen können. Dazu erhalten Sie in der Übung nach der Abgabe eine neue Aufgabe, die Sie ohne Nachschlagen
zügig lösen können sollen. Bereiten Sie sich also gut vor!


## Aufgabe 1: Dateisysteme &ndash; FAT

Helfen Sie dem Pokémon-Forschungsteam, die Daten eines antiken FAT-Speichers zu rekonstruieren. Der Speicher verwendet 4 Bytes pro Cluster statt der heute üblichen 4 kB.

### Daten

| Index | FAT       | Cluster [je 4 Byte]   |
|-------|-----------|-----------------------|
|  0    | 0x0000    | Bisa                  |
|  1    | 5         | Wir                   |
|  2    | 31        | E8gm                  |
|  3    | 0x0000    | Pika                  |
|  4    | 8         | http                  |
|  5    | 14        | <3 E                  |
|  6    | 0x0000    | Merr                  |
|  7    | 29        | -Aer                  |
|  8    | 9         | s://                  |
|  9    | 10        | www.                  |
| 10    | 11        | yout                  |
| 11    | 15        | ube.                  |
| 12    | 0x0000    | y ch                  |
| 13    | 0x0000    | rist                  |
| 14    | EOF       | voli                  |
| 15    | 16        | com/                  |
| 16    | 22        | watc                  |
| 17    | 0x0000    | mas_                  |
| 18    | 7         | Mega                  |
| 19    | 0x0000    | rand                  |
| 20    | EOF       | tyl_                  |
| 21    | 0x0000    | omst                  |
| 22    | 2         | h?v=                  |
| 23    | 0x0000    | uff_                  |
| 24    | 0x0000    | FooB                  |
| 25    | EOF       | PlI_                  |
| 26    | 0x0000    | sam_                  |
| 27    | 0x0000    | Knof                  |
| 28    | 0x0000    | ensa                  |
| 29    | 20        | odac                  |
| 30    | 0x0000    | Blab                  |
| 31    | 25        | ARGv                  |

### Stammverzeichnis

| Dateiname     | Datum      | Größe    | Startindex    |
|---------------|------------|----------|---------------|
| eevee.txt     | 04.02.2024 | 12 Bytes |  1            |
| song.txt      | 13.03.2007 | 43 Bytes |  4            |
| lost.txt      | 01.01.1970 | 15 Bytes | 18            |

1. Rekonstruieren Sie alle drei Dateien aus dem Stammverzeichnis. Geben Sie die Clusterkette und den Text in Ihrer Lösung an.
2. Speichern Sie anschließend folgende Nachricht im FAT-Speicher: `Relaxo ist mein Spirit-Pokémon`. Überschreiben Sie dabei nur freie Cluster. Das erste Cluster soll an Position 3 stehen. Nutzen Sie jeweils das nächstfolgende freie Cluster für Ihre Clusterkette und ergänzen Sie das Stammverzeichnis entsprechend (`Relaxo.txt`).


## Aufgabe 2: Dateisysteme &ndash; ext2

Gegeben sei ein **ext2-Dateisystem** mit folgenden Eigenschaften:

- Clustergröße: 4 Bytes
- 12 direkte Clusteradressen pro Inode
- Clusteradressen sind 4 Byte lang

### Inode Tabelle

| Inode | Typ         | Größe     | Direkte Clusteradressen             |
|-------|-------------|-----------|-------------------------------------|
|  1    | Verzeichnis | 64 Bytes  | 105, 203, 87, 156, ...              |
|  8    | Datei       | 13 Bytes  | 42, 199, 73, 8                      |
| 17    | Datei       | 16 Bytes  | 301, 15, 222, 89                    |
| 29    | Datei       | 30 Bytes  | 50, 178, 12, 234, 99, 9, 188, 241   |

### Inode 1: Cluster-Inhalte des Wurzelverzeichnisses

| Name          | Inode |
|---------------|-------|
| starter.txt   |  8    |
| legend.txt    | 17    |
| team.txt      | 29    |

### Datencluster

| Cluster   | Inhalt    |
|-----------|-----------|
| 8         | i^-^      |
| 9         | ames      |
| 12        | ket_      |
| 15        | ou_i      |
| 42        | Pika      |
| 50        | Team      |
| 73        | Evol      |
| 89        | tark      |
| 99        | ie+J      |
| 118       | igel      |
| 167       | Glur      |
| 178       | _Roc      |
| 188       | Mauz      |
| 199       | chu+      |
| 222       | st_s      |
| 234       | Jess      |
| 241       | i!?@      |
| 245       | lum_      |
| 301       | Raik      |

1. Wie lauten die Inhalte der drei Dateien im Wurzelverzeichnis?
2. Ein neuer Eintrag *shiny.txt* mit Inode 35 soll zum Wurzelverzeichnis hinzugefügt werden. Die Datei soll den Inhalt <code>Shiny-Suche läuft!</code> enthalten. Beginnen Sie die Belegung bei Clusteradresse 240. Gehen Sie davon aus, dass alle in der Tabelle aufgeführten Cluster bereits belegt sind und alle nicht aufgeführten Cluster noch frei sind. Tragen Sie die benötigten Einträge in die Markdown-Tabelle ein und passen Sie alle betroffenen Tabellen entsprechend an.



## Aufgabe 3: Prozessverwaltung &ndash; Scheduling

In dieser Aufgabe vertiefen wir das Wissen zu zwei Scheduling-Algorithmen:

1. **Round-Robin Scheduling** (präemptiv) mit Zeitscheiben von 5 ms. Initialisierung: Alle bei t=0 verfügbaren Prozesse werden alphabetisch sortiert (A, B, D, E). Einreihungsregel: Unterbrochene Prozesse werden immer am Ende der aktuellen Ready-Queue eingereiht.
2. **Shortest Job First (SJF) Scheduling** (nicht-präemptiv), bei dem jeweils der Prozess mit der kürzesten Restrechenzeit aus der Ready-Queue gewählt wird. Bei gleicher Rechenzeit entscheidet die alphabetische Reihenfolge. (<a href="https://de.wikipedia.org/wiki/Shortest-Job-Next#Beispiel">siehe Wikipedia</a>).

Helfen Sie Professor Eich dabei, die Rechenkapazität des PCs zu verwalten. Es sollen die folgenden fünf Prozesse gerechnet werden:

| Prozesse      | Verfügbar nach    | Rechenzeit    |
|---------------|-------------------|---------------|
| A             | 0 ms              |  7 ms         |
| B             | 0 ms              |  5 ms         |
| C             | 3 ms              |  3 ms         |
| D             | 0 ms              | 13 ms         |
| E             | 0 ms              |  9 ms         |

Geben Sie für **beiden** Scheduling-Verfahren folgende Informationen an:
1. In welcher *Reihenfolge* das Scheduling-Verfahren die Prozesse bearbeitet sowie die jeweilige Ausführungsdauer jedes Durchlaufs (bei präemptiven Verfahren können Prozesse mehrfach vorkommen). Beachten Sie dabei, dass nicht alle Prozesse sofort verfügbar sind.
2. Für jeden Prozess die *Laufzeit* (Turnaround Time). Dies ist die Zeitspanne von der Ankunft eines Prozesses bis zu seiner vollständigen Ausführung (Fertigstellung).
3. Für jeden Prozess die *Wartezeit* (Waiting Time). Die Wartezeit eines Prozesses ist die Gesamtzeit, die er in der Ready-Queue verbringt (Turnaround Time minus tatsächliche Rechenzeit).
4. Die Anzahl der *Kontextwechsel* (Context Switches) vom Start bis zur Fertigstellung aller Prozesse.

Vergleichen Sie die Ergebnisse beider Scheduling-Verfahren. Welche Eigenschaften (s. Vorlesung) priorisieren die Scheduling-Verfahren.
