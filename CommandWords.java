/**
 * Classe CommandWords - contient la liste des mots de commande reconnus.
 * Elle sert de dictionnaire au Parser.
 *
 * @author Mehdi
 * @version 1.1
 */
public class CommandWords
{
    private final String[] aValidCommands = { 
        "go", "help", "quit", "look", "back", "take", "drop", "items", "eat", "test", "oxygene"
    };

    /**
     * Constructeur par défaut
     */
    public CommandWords() {
    }

    /**
     * Vérifie si une chaîne donnée est une commande valide. 
     * @param pString La chaîne à tester.
     * @return true si la commande existe, false sinon.
     */
    public boolean isCommand(final String pString)
    {
        for (String vCommand : this.aValidCommands) {
            if (vCommand.equals(pString))
                return true;
        }
        return false;
    }
    
    /**
     * Retourne toutes les commandes valides sous forme de String.
     * Utile pour la méthode printHelp() du GameEngine.
     * @return Une chaîne de caractères contenant les commandes disponibles.
     */
    public String getCommandList() 
    {
        StringBuilder vCommands = new StringBuilder();
        for(String vCommand : aValidCommands) {
            vCommands.append(vCommand).append(" ");
        }
        return vCommands.toString();
    }
}