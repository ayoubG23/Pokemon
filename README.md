 #  Pokémon Spiel – Abschlussprojekt



##  Abschlussbericht

(Neueste Version vom Spiel (mit der .jar) liegt in Emprovements-Branch!)

###  Spielbeschreibung

In unserem Pokémon-Spiel treten zwei Teams gegeneinander an, wobei sie jeweils aus 4 Pokémon wählen und rundenbasiert gegeneinander kämpfen. Ziel ist es, alle gegnerischen Pokémon zu besiegen. Das Spiel bietet eine grafische Benutzeroberfläche (GUI), durch die der  menschliche Spieler gegen einen Bot spielen kann.

###  Spielregeln

- Zu Beginn wählt der Spieler jeweils die Pokémon von dem Bot und sich selbst.
- Im Kampf wählt man pro Runde eine Attacke oder einen Wechsel aus.
- Die Attacken haben verschiedene Effekte (Schaden, Statusveränderungen etc.).
- Das Spiel ist rundenbasiert – das schnellere Pokémon greift zuerst an.
- Der Kampf endet, wenn alle Pokémon eines Teams besiegt wurden.

---

###  Technische Umsetzung

####  GUI (Design)
- Aufbau mit JavaFX.
- Pokémon werden visuell dargestellt (Bilder, Health-Bars, Buttons zur Attackenwahl).
- Dynamische Anzeigen für Textausgaben und Statusveränderungen.
- Hauptmenü, Auswahlbildschirm und Kampfansicht gestaltet.

####  Spiellogik
- Die Grundstruktur des Spiels wurde zuerst mit einer einfachen Logik umgesetzt:
  - Kampfabfolge
  - Schadensberechnung
  - Siegbedingung
- Diese Basislogik war die Grundlage für spätere Erweiterungen.

####  Bot (KI)
- Der Bot wurde implementiert, um automatisch gegen einen Spieler zu kämpfen.
- Verbunden über ein Interface, das mit der Spiellogik interagiert.
- Verbesserte Entscheidungslogik basierend auf der Spielsituation.

####  Pokémon- und Attackenklassen
- Jedes Pokémon besitzt eigene Stats, Typen, aktuelle Statuseffekte, aktuelle Statusveränderungen und Attacken.
- Diese sind dem wahren Pokemon's nachempfunden und bieten im Spiel einen realistischen Pokemonkampf.
- Attacken wurden als eigene Klassen mit individuellen Effekten modelliert.
- Erweiterbarkeit durch neue Attacken/Pokémon ist gegeben.

---

###  Wer hat was gemacht?

| Person    | Aufgabenbereich                                                                 |
|-----------|----------------------------------------------------------------------------------|
| **Ammar** | Design der GUI, Erstellung und Einbindung der Bilder                         |
| **Mike** | Erstellung der Pokémon- und Attackenklassen, GUI-Verbesserungen, `.jar`-Export |
| **Ayoub** | Verbesserung des KI-Bots, Anbindung der Interfaces                            |
| **Abdul Jalil** | Grundlage der Spiellogik, erste funktionierende Game-Version                  |

---

##  Anleitung

###  Projekt ausführen (Schritt-für-Schritt)

**Voraussetzungen:**
- Java Runtime Environment (JRE) **Version 17 oder höher** installiert.

**Ausführung:**
1. Repository clonen oder als ZIP herunterladen. (bitte den Emprovements Branch) →
2. Konsole öffnen → navigiere zu dem Ordner mit der .jar:
```bash
java --module-path *Pfad zu javafx library* --add-modules javafx.base,javafx.controls,javafx.graphics,javafx.fxml -jar PokemonProject-1.0-SNAPSHOT.jar
```

---

###  Spielanleitung

- **Startbildschirm:**  
  Wähle dein Team aus den verfügbaren Pokémon aus, sowie das Team des Bots.

- **Kampfphase:**  
  Pro Runde wählst du eine deiner verfügbaren Attacken aus (Oder wechselst).

- **Ziel:**  
  Besiege alle gegnerischen Pokémon.

---


