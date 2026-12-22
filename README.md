# The Last Maintenance

Jeu d'aventure textuel avec interface graphique, écrit en Java (Swing).

L'IA centrale MODOS coupe l'oxygène du complexe pour économiser son énergie. Vous êtes le dernier ingénieur de garde : rejoignez son sanctuaire avant de manquer d'air.

<p>
  <img src="captures/antichambre.png" alt="L'antichambre, gardée par le Major-Bot" width="32%">
  <img src="captures/inventaire.png" alt="La serre et l'inventaire du joueur" width="32%">
  <img src="captures/victoire.png" alt="Le sanctuaire et le message de victoire" width="32%">
</p>

## But du jeu

- Trouver, parmi 11 salles, le chemin de l'atelier jusqu'au sanctuaire de MODOS.
- Chaque déplacement consomme de l'oxygène : au 20e, la partie est perdue.
- En route, ramasser des objets sans dépasser le poids maximal.

## Lancer le jeu

Il faut un JDK, version 8 ou plus récente (testé avec Java 21). Dans le dossier du projet :

```
javac -encoding UTF-8 *.java
java Game
```

Avec BlueJ : ouvrir le dossier du projet, faire un clic droit sur `Game`, puis choisir `new Game()`.

## Commandes

| Commande | Effet |
| --- | --- |
| `go <direction>` | Se déplacer : `north`, `south`, `east`, `west`, `up` ou `down` |
| `back` | Revenir dans la salle précédente |
| `look` | Revoir la description de la salle |
| `take <objet>`, `drop <objet>` | Ramasser ou poser un objet |
| `items` | Voir l'inventaire et son poids |
| `eat <objet>` | Manger un objet |
| `oxygene` | Voir l'oxygène restant |
| `test <fichier>` | Jouer les commandes écrites dans un fichier |
| `help`, `quit` | Afficher l'aide, quitter |

## Organisation du code

| Classe | Rôle |
| --- | --- |
| `Game` | Point de départ : crée le moteur et la fenêtre |
| `GameEngine` | Règles du jeu et exécution des commandes |
| `UserInterface` | Fenêtre Swing : image, texte, saisie, bouton d'aide |
| `Parser`, `CommandWords`, `Command` | Transforment le texte tapé en commande connue |
| `Player` | Position, oxygène, inventaire et salles déjà visitées |
| `Room` | Une salle : description, image, sorties et objets |
| `Item`, `ItemList` | Un objet, et une liste d'objets |

Notions utilisées : programmation orientée objet, collections (`HashMap`, `Stack`), interface Swing, lecture de fichiers.

## Tests

Trois fichiers rejouent des commandes automatiquement : `court.txt`, `exploration.txt` et `gagne.txt`. Dans le jeu, taper par exemple `test gagne.txt`. Le plus complet, `exploration.txt`, passe par les 11 salles et vérifie que la trappe ne se remonte pas.

## Contexte

Projet réalisé seul à l'ESIEE Paris en 2025-2026 (environ 20 h). Il part de « World of Zuul », l'exemple du livre *Objects First with Java* de David J. Barnes et Michael Kölling, étudié en cours.

Les images des salles ont été créées avec l'aide d'une IA (Claude), d'après les descriptions du jeu.
