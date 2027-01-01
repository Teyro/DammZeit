# Auch der eigene Code wird geschrumpft. Was das Manifest nennt (Activities, Widgets, Empfänger), behält R8 von selbst;
# wer Klassen beim Namen anspricht (Reflexion), braucht hier eine eigene Regel.
-dontwarn org.jetbrains.annotations.**
