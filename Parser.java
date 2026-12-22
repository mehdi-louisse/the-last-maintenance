import java.util.StringTokenizer;

/**
 * Classe Parser - Lecteur de commandes pour le jeu Zuul.
 * Ce parser lit l'entrée de l'utilisateur et tente de l'interpréter
 * comme une commande "aventure". Il convertit l'entrée en un objet de la classe Command.
 * * @author Mehdi
 * @version 2026.04.12
 */
public class Parser 
{
    private CommandWords aCommandWords;

    /**
     * Constructeur par défaut. 
     * Initialise l'objet contenant la liste des mots de commande valides.
     */
    public Parser() 
    {
        this.aCommandWords = new CommandWords();
    } // Parser()

    /**
     * Analyse la ligne tapée par l'utilisateur.
     * @param pInputLine La chaîne de caractères tapée par l'utilisateur.
     * @return La commande interprétée sous forme d'objet Command.
     */
    public Command getCommand(final String pInputLine) 
    {
        String vWord1 = null;
        String vWord2 = null;

        // Utilisation d'un tokenizer pour séparer les mots de la ligne
        StringTokenizer vTokenizer = new StringTokenizer(pInputLine);
        if (vTokenizer.hasMoreTokens()) {
            vWord1 = vTokenizer.nextToken(); // récupère le premier mot
        }
        if (vTokenizer.hasMoreTokens()) {
            vWord2 = vTokenizer.nextToken(); // récupère le deuxième mot
        }

        // Vérifie si le premier mot est une commande valide
        if (this.aCommandWords.isCommand(vWord1)) {
            return new Command(vWord1, vWord2);
        } else {
            return new Command(null, vWord2);
        }
    } // getCommand()

    /**
     * Affiche la liste des commandes valides.
     * @return Une chaîne de caractères contenant toutes les commandes disponibles.
     */
    public String getCommandString() 
    {
        return this.aCommandWords.getCommandList();
    } // getCommandString()

} // Parser