# The Last Maintenance

Jeu d'aventure textuel en Java (Swing) : l'IA MODOS a coupé l'oxygène du complexe, et il faut rejoindre son sanctuaire depuis l'atelier en 11 salles avant de manquer d'air.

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

JDK 8+ (testé sous Java 21) :

```bash
javac -encoding UTF-8 *.java
java Game

```

Sous BlueJ : clic droit sur `Game` -> `new Game()`.

## Classes principales

* `Game` / `GameEngine` : lancement et boucle de commandes
* `UserInterface` : fenêtre Swing (visuel, log, champ texte, aide)
* `Parser`, `CommandWords`, `Command` : analyse des entrées
* `Player` : salle courante, oxygène, inventaire, historique (`Stack`)
* `Room` : sorties (`HashMap`), image, objets
* `Item`, `ItemList` : objets et poids

## Scénarios de test

Fichiers de commandes rejouables en jeu via `test <fichier>` : `court.txt`, `exploration.txt` (parcourt les 11 salles et vérifie que la trappe ne se remonte pas) et `gagne.txt`.

## Contexte

Projet perso / TP à l'ESIEE Paris (2025-2026, ~20 h), basé sur *World of Zuul* (*Objects First with Java*). Design du README fait avec Claude ; visuels des salles générés avec Claude.
