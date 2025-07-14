 # 🕹️ Pokémon Spiel – Abschlussprojekt



## 📜 Abschlussbericht

### 🎮 Spielbeschreibung

In unserem Pokémon-Spiel treten zwei Spieler gegeneinander an, wobei sie jeweils ein Team aus Pokémon wählen und rundenbasiert gegeneinander kämpfen. Ziel ist es, alle gegnerischen Pokémon zu besiegen. Das Spiel bietet eine grafische Benutzeroberfläche (GUI), durch die sowohl menschliche Spieler als auch ein KI-gesteuerter Bot spielen können.

### 📏 Spielregeln

- Zu Beginn wählen beide Spieler (oder ein Spieler + Bot) jeweils ihre Pokémon.
- Im Kampf wählt man pro Runde eine Attacke aus.
- Die Attacken haben verschiedene Effekte (Schaden, Statusveränderungen etc.).
- Das Spiel ist rundenbasiert – der schnellere Pokémon greift zuerst an.
- Der Kampf endet, wenn alle Pokémon eines Teams besiegt wurden.

---

### ⚙️ Technische Umsetzung

#### 🖼️ GUI (Design)
- Aufbau mit JavaFX.
- Pokémon werden visuell dargestellt (Bilder, Health-Bars, Buttons zur Attackenwahl).
- Dynamische Anzeigen für Textausgaben und Statusveränderungen.
- Hauptmenü, Auswahlbildschirm und Kampfansicht gestaltet.

#### 🧠 Spiellogik
- Die Grundstruktur des Spiels wurde zuerst mit einer einfachen Logik umgesetzt:
  - Kampfabfolge
  - Schadensberechnung
  - Siegbedingung
- Diese Basislogik war die Grundlage für spätere Erweiterungen.

#### 🤖 Bot (KI)
- Der KI-Bot wurde implementiert, um automatisch gegen einen Spieler zu kämpfen.
- Verbunden über ein Interface, das mit der Spiellogik interagiert.
- Verbesserte Entscheidungslogik basierend auf der Spielsituation.

#### 🧬 Pokémon- und Attackenklassen
- Jedes Pokémon besitzt eigene Stats, Typen und Attacken.
- Attacken wurden als eigene Klassen mit individuellen Effekten modelliert.
- Erweiterbarkeit durch neue Attacken/Pokémon ist gegeben.

---

### 👥 Wer hat was gemacht?

| Person    | Aufgabenbereich                                                                 |
|-----------|----------------------------------------------------------------------------------|
| **Ammar** | Design der GUI, Erstellung und Einbindung der Bilder                         |
| **Mike** | Erstellung der Pokémon- und Attackenklassen, GUI-Verbesserungen, `.jar`-Export |
| **Ayoub** | Verbesserung des KI-Bots, Anbindung der Interfaces                            |
| **Abdul Jalil** | Grundlage der Spiellogik, erste funktionierende Game-Version                  |

---

## 🛠️ Anleitung

### 1️⃣ Projekt ausführen (Schritt-für-Schritt)

**Voraussetzungen:**
- Java Runtime Environment (JRE) **Version 17 oder höher** installiert.

**Ausführung:**
1. Repository clonen oder als ZIP herunterladen.
2. Im Projektverzeichnis die Datei `PokemonSpiel.jar` finden.
3. Doppelklick auf die `.jar`-Datei zum Starten des Spiels.

> Alternativ:  
> Konsole öffnen → `java -jar PokemonSpiel.jar`

---

### 2️⃣ Spielanleitung

- **Startbildschirm:**  
  Wähle dein Team aus den verfügbaren Pokémon aus.

- **Kampfphase:**  
  Pro Runde wählst du eine deiner verfügbaren Attacken aus.

- **Ziel:**  
  Besiege alle gegnerischen Pokémon.

- **Hinweis:**  
  Wenn du gegen den Bot spielst, wird dieser automatisch handeln.

---


