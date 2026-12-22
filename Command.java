
/**
 * Classe Command - définit une commande du jeu.
 * Une commande est composée d'un mot-clé et d'un éventuel second mot.
 *
 * @author Mehdi
 * @version 1.1
 */
public class Command
{ 
    private String aCommandWord;
    private String aSecondWord;
    
    /**
     * Crée un objet commande.
     * @param pCommandWord Le premier mot de la commande (null si inconnu).
     * @param pSecondWord Le second mot de la commande.
     */
    public Command(final String pCommandWord, final String pSecondWord)
    {
        this.aCommandWord = pCommandWord;
        this.aSecondWord = pSecondWord;
    }
    
    /** 
     * @return Le premier mot de la commande.
     */
    public String getCommandWord() { return this.aCommandWord; }
    
    
    /** 
     * @return Le second mot de la commande. 
     */
    public String getSecondWord() { return this.aSecondWord; }
    
    /** 
     * @return true si la commande possède un second mot.
     */
    public boolean hasSecondWord()
    {
        return this.aSecondWord != null;
    }
    
    /** 
     * @return true si la commande est inconnue. 
     */
    public boolean isUnknown()
    {
        return this.aCommandWord == null;
    }
} // Command
