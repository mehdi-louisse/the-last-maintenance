# The Last Maintenance

Jeu d'aventure textuel en Java : l'IA MODOS a coupé l'oxygène du complexe, et il faut rejoindre son sanctuaire depuis l'atelier en 11 salles avant de manquer d'air.

<p>
  <img src="captures/antichambre.png" alt="Antichambre et Major-Bot" width="32%">
  <img src="captures/inventaire.png" alt="Serre et inventaire" width="32%">
  <img src="captures/victoire.png" alt="Sanctuaire et victoire" width="32%">
</p>

## Règles

- 20 déplacements max (au 20e, c'est fini).
- Gestion du poids d'inventaire en ramassant/posant des objets.
- Commandes : `go <north|south|east|west|up|down>`, `back`, `look`, `take <objet>`, `drop <objet>`, `items`, `eat <objet>`, `oxygene`, `test <fichier>`, `help`, `quit`.

## Compilation et lancement

Design par Claude AI

JDK 8+ (testé sous Java 21) :

```bash
javac -encoding UTF-8 *.java
java Game

