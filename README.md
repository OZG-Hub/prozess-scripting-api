# Prozess Scripting-API

Eine öffentliche API für Prozessmodellierer.<br>
Die offizielle und ausführlichere Dokumentation der Methoden findet sich im Javadoc der Methoden.<br>
Eine Zusammenfassung der Methoden kann man in der [Dokumentation für Online-Diensteanbieter](https://doku.pmp.seitenbau.com/display/DFO/Scripting-API+v1) finden.

## Änderung des Versionierungsschemas ab Release 1.218

Bis Release `1.217` wurde die Minor-Version je Release um 1 erhöht, die letzte Stelle zählte innerhalb der Minor-Version fortlaufend (z.B. `1.216.7`, `1.217.2`).<br>
Ab Release `1.218` behält die letzte Stelle ihre Funktion als fortlaufender Zähler, wird aber nicht mehr pro Minor-Version zurückgesetzt.<br>
Sie kann daher große Sprünge machen: Auf `1.218.21857` kann z.B. `1.219.22000` folgen.<br>
Für den Versionsvergleich ist das unproblematisch, da jede neuere Version eine höhere Gesamtversion hat.<br>
Die letzte Stelle ist also kein Patch-Stand innerhalb der Minor-Version und sollte nicht als Anzahl von Änderungen interpretiert werden.
