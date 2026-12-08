# Donnerkuppel

Kleine Java-Konsolenanwendung, die einen automatischen Arena-Kampf zwischen zwei zufällig erzeugten Figuren simuliert. Die Startreihenfolge wird ausgelost. Danach greifen die Figuren abwechselnd an, bis eine von ihnen keine Lebenspunkte mehr hat. Stärke beeinflusst den Schaden und Geschick die Ausweichchance.

## Lokal ausführen

Im Repository-Ordner mit JDK 17 oder neuer ausführen.

```bash
javac --release 17 -encoding UTF-8 Main.java Fighter.java
java Main
```

Das Programm zeigt den Kampfverlauf, den Sieger und den Endstand in der Konsole. Die Besetzung und der Ablauf können sich bei jedem Start ändern.

[`Main.java`](Main.java) steuert den Ablauf. [`Fighter.java`](Fighter.java) enthält Figurenwerte, Schadensberechnung und Ausweichlogik. Das Projekt nutzt die Java-Standardbibliothek und enthält keine automatisierten Tests.
