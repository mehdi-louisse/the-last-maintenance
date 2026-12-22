/**
 * Classe Game - Classe principale qui lance le jeu.
 * Elle crée le moteur de jeu et l'interface utilisateur.
 * * @author Mehdi
 * @version 2026.04.12
 */
public class Game {
    private UserInterface aGui;
    private GameEngine aEngine;

    /**
     * Constructeur de la classe Game.
     * Initialise le moteur et l'interface, puis les connecte.
     */
    public Game() {
        this.aEngine = new GameEngine();
        this.aGui = new UserInterface(this.aEngine);
        this.aEngine.setGui(this.aGui);
    } // Game()

    /**
     * Point d'entrée du programme : lance le jeu sans passer par BlueJ.
     * @param pArgs Arguments de la ligne de commande (non utilisés).
     */
    public static void main(final String[] pArgs) {
        new Game();
    } // main()
} // Game
