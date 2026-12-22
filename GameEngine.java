import java.util.Stack;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/**
 * GameEngine - Le moteur logique du jeu Zuul (Version Réingéniée).
 * Cette classe gère l'interprétation des commandes et la coordination.
 * La logique liée au joueur est désormais dans la classe Player.
 * * @author Mehdi
 * @version 5.0 
 */
public class GameEngine {
    private Parser aParser;
    private UserInterface aGui;
    private Player aPlayer;

    /**
     * Constructeur : initialise le parser et crée le monde.
     */
    public GameEngine() {
        this.aParser = new Parser();
        this.createRooms();
    }

    /**
     * Connecte l'interface graphique au moteur.
     */
    public void setGui(final UserInterface pGui) {
        this.aGui = pGui;
        this.printWelcome();
    }

    /**
     * Crée les pièces, les sorties, les items et le joueur.
     */
    private void createRooms() {
        //  Création des salles
        Room vAtelier = new Room("dans votre atelier de maintenance. L'oxygène est faible.", "atelier.png");
        Room vCouloir = new Room("dans le couloir central, le carrefour des câbles de l'IA.", "couloir.png");
        Room vRecyclage = new Room("dans la salle de recyclage remplie de débris métalliques.", "recyclage.png");
        Room vLaboTest = new Room("dans le laboratoire de test. Les bobines électriques crépitent.", "labo.png");
        Room vAscenseur = new Room("sur la plateforme de l'ascenseur de service.", "ascenseur.png");
        Room vSerre = new Room("dans la serre hydroponique sous les lampes UV.", "serre.png");
        Room vHubTeleport = new Room("dans le hub de téléportation à la lueur bleutée.", "hub.png");
        Room vStockageCryo = new Room("dans la zone de stockage cryogénique. Le sol est givré.", "cryo.png");
        Room vVentilateurs = new Room("devant les ventilateurs géants. Une trappe est ouverte au sol.", "ventilo.png");
        Room vAntichambre = new Room("dans l'antichambre du noyau. Le Major-Bot vous surveille.", "antichambre.png");
        Room vSanctuaire = new Room("dans le sanctuaire de MODOS. C'est ici que tout se joue.", "sanctuaire.png");

        //  Création des Items
        Item vCutter = new Item("cutter", "un cutter plasma usé", 2);
        Item vNote = new Item("note", "une note froissée indiquant 'Code: 0451'", 1);
        Item vFusible = new Item("fusible", "un fusible de rechange encore chaud", 3);
        Item vPlante = new Item("plante", "une plante mutante qui semble vous fixer", 5);
        Item vClef = new Item("pass", "une carte d'accès magnétique de niveau 4", 1);
        Item vCookie = new Item("cookie", "un cookie magique qui augmente la force", 1);

        //  Placement des Items dans les salles
        vAtelier.addItem(vCutter);
        vAtelier.addItem(vNote);
        vRecyclage.addItem(vClef);
        vLaboTest.addItem(vFusible);
        vSerre.addItem(vPlante);
        vAtelier.addItem(vCookie);

        //  Définition des sorties
        vAtelier.setExit("north", vCouloir);
        vCouloir.setExit("south", vAtelier);
        vCouloir.setExit("east", vLaboTest);
        vCouloir.setExit("west", vRecyclage);
        vCouloir.setExit("up", vAscenseur);
        vRecyclage.setExit("east", vCouloir);
        vLaboTest.setExit("west", vCouloir);
        vAscenseur.setExit("north", vSerre);
        vAscenseur.setExit("east", vAntichambre);
        vAscenseur.setExit("west", vHubTeleport);
        vAscenseur.setExit("down", vCouloir);
        vSerre.setExit("south", vAscenseur);
        vHubTeleport.setExit("east", vAscenseur);
        vHubTeleport.setExit("north", vStockageCryo);
        vStockageCryo.setExit("east", vVentilateurs);
        vStockageCryo.setExit("west", vAscenseur);
        vVentilateurs.setExit("west", vStockageCryo);
        vVentilateurs.setExit("down", vRecyclage);
        vAntichambre.setExit("north", vSanctuaire);
        vAntichambre.setExit("west", vAscenseur);
        vSanctuaire.setExit("south", vAntichambre);

        this.aPlayer = new Player("Mehdi", vAtelier);
    }

    /**
     * Analyse et exécute la commande tapée.
     */
    public void interpretCommand(final String pCommandLine) {
        this.aGui.println("> " + pCommandLine);
        Command vCommand = this.aParser.getCommand(pCommandLine);

        if (vCommand.isUnknown()) {
            this.aGui.println("Je ne comprends pas ce que vous voulez dire...");
            return;
        }

        String vCommandWord = vCommand.getCommandWord();
        switch (vCommandWord) {
            case "help":
                this.printHelp();
                break;
            case "go":
                this.goRoom(vCommand);
                break;
            case "look":
                this.look();
                break;
            case "back":
                this.back(vCommand);
                break;
            case "take":
                this.take(vCommand);
                break;
            case "drop":
                this.drop(vCommand);
                break;
            case "test":
                this.test(vCommand);
                break;
            case "oxygene":
                this.oxygene();
                break;
            case "items":
                this.items();
                break;
            case "eat":
                this.eat(vCommand);
                break;
            case "quit":
                if (vCommand.hasSecondWord()) this.aGui.println("Quitter quoi ?");
                else this.endGame();
                break;
        }
    }
    
    private void printWelcome() {
        this.aGui.println("Bienvenue dans le système MODOS.");
        this.aGui.println("Zuul-OS est une interface de survie orbitale.");
        this.aGui.println("Tapez 'help' si vous avez besoin d'aide.");
        this.aGui.println("");
        this.printLocationInfo();
    }
    
    private void oxygene() {
        int vRemaining = this.aPlayer.getMovesLeft();
        this.aGui.println("Réserve d'oxygène (" + vRemaining + "%) !");
    }

    private void printLocationInfo() {
        this.aGui.println(this.aPlayer.getCurrentRoom().getLongDescription());
        if (this.aPlayer.getCurrentRoom().getImageName() != null) {
            this.aGui.showImage(this.aPlayer.getCurrentRoom().getImageName());
        }
    }

    private void goRoom(final Command pCommand) {
        if (!pCommand.hasSecondWord()) {
            this.aGui.println("Aller où ? (go + direction)");
            return;
        }
        String vDirection = pCommand.getSecondWord();
        Room vNextRoom = this.aPlayer.getCurrentRoom().getExit(vDirection);

        if (vNextRoom == null) {
            this.aGui.println("Il n'y a pas de porte dans cette direction !");
        } else {
            this.aPlayer.walkTo(vNextRoom);
            this.aPlayer.decrementMoves();
            
            int vRemaining = this.aPlayer.getMovesLeft();
            if (vRemaining <= 3 && vRemaining > 0) {
                this.aGui.println("ATTENTION : Réserve d'oxygène critique (" + vRemaining + "%) !");
            }

            if (this.aPlayer.isDead()) {
                this.aGui.println("ERREUR SYSTÈME : Énergie critique. Support vital coupé.");
                this.aGui.println("GAME OVER.");
                this.endGame();
                return;
            }
            
            this.printLocationInfo();
            if (this.aPlayer.getCurrentRoom().getLongDescription().contains("sanctuaire")) {
            this.aGui.println("BRAVO ! Vous avez atteint le noyau de MODOS à temps.");
            this.aGui.println("Le système est stabilisé. Vous avez gagné !");
            this.endGame();
        }
            
        }
        
    }
    
    
    private void look() {
        this.printLocationInfo();
    }

    private void back(final Command pCommand) {
        if (pCommand.hasSecondWord()) {
            this.aGui.println("La commande 'back' ne prend pas d'argument.");
            return;
        }
        if (!this.aPlayer.goBack()) {
            this.aGui.println("Impossible de revenir en arrière depuis cette salle.");
            return;
        }
        this.aPlayer.decrementMoves();
            
        int vRemaining = this.aPlayer.getMovesLeft();
        if (vRemaining <= 3 && vRemaining > 0) {
        this.aGui.println("ATTENTION : Réserve d'oxygène critique (" + vRemaining + "%) !");
        }

        if (this.aPlayer.isDead()) {
            this.aGui.println("ERREUR SYSTÈME : Énergie critique. Support vital coupé.");
            this.aGui.println("GAME OVER.");
            this.endGame();
            return;
        }
        this.printLocationInfo();
    }

    
    private void eat(final Command pCommand) {
        if (!pCommand.hasSecondWord()) {
            this.aGui.println("Manger quoi ?");
            return;
        }

        String vItemName = pCommand.getSecondWord();
        String vResult = this.aPlayer.eat(vItemName);
        this.aGui.println(vResult);
    }
    
    private void take(final Command pCommand) 
    {
        if (!pCommand.hasSecondWord()) {
            this.aGui.println("Prendre quoi ?");
            return;
        }
        String vItemName = pCommand.getSecondWord();
        Room vCurrentRoom = this.aPlayer.getCurrentRoom();
    
        Item vItem = vCurrentRoom.getItem(vItemName);
    
        if (vItem == null) {
            this.aGui.println("Cet objet n'est pas ici !");
            return;
        }
    
        String vResult = this.aPlayer.take(vItem);
        this.aGui.println(vResult);
    
        if (this.aPlayer.getItem(vItemName) != null) {
            vCurrentRoom.removeItem(vItemName);
        }
    }
    
    
    /**
     * Exécute une série de commandes à partir d'un fichier texte (Ex 7.29).
     * Sert de test de non-régression après la réingénierie. 
     */
    private void test(final Command pCommand) 
    {
        if (!pCommand.hasSecondWord()) {
            this.aGui.println("Quel fichier voulez-vous tester ?");
            return;
        }

        String vFileName = pCommand.getSecondWord();
    
        try {
            Scanner vScanner = new Scanner(new File(vFileName));
        
            while (vScanner.hasNextLine()) {
                String vLigne = vScanner.nextLine();
                this.interpretCommand(vLigne);
            }
        
            vScanner.close();
        } 
        catch (FileNotFoundException pE) {
            this.aGui.println("Erreur : Fichier " + vFileName + " introuvable.");
        }
    }

    private void drop(final Command pCommand) {
        if (!pCommand.hasSecondWord()) {
            this.aGui.println("Lâcher quoi ?");
            return;
        }
        String vItemName = pCommand.getSecondWord();
        Item vItem = this.aPlayer.drop(vItemName);
        if (vItem == null) {
            this.aGui.println("Vous ne possédez pas cet objet.");
        } else {
            this.aPlayer.getCurrentRoom().addItem(vItem);
            this.aGui.println("Vous avez déposé : " + vItemName);
        }
    }

    private void items() {
        this.aGui.println(this.aPlayer.getInventoryString());
    }

    private void printHelp() {
        this.aGui.println("Vous êtes perdu dans la station.");
        this.aGui.println("Vos commandes sont : " + this.aParser.getCommandString());
    }

    private void endGame() {
        this.aGui.println("Déconnexion du système. Au revoir.");
        this.aGui.enable(false);
    }
}