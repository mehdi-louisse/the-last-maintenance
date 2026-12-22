/**
 * Classe Item - un objet du jeu d'aventure.
 * Un item possède un nom, une description et un poids.
 * * @author Mehdi
 * @version 2026.04.12
 */
public class Item
{
    private String aName;
    private String aDescription;
    private int    aWeight;

    /**
     * Constructeur naturel de la classe Item.
     * @param pName Le nom de l'objet (utilisé comme clé).
     * @param pDescription La description textuelle de l'objet.
     * @param pWeight Le poids de l'objet (en kg).
     */
    public Item(final String pName, final String pDescription, final int pWeight)
    {
        this.aName = pName;
        this.aDescription = pDescription;
        this.aWeight = pWeight;
    }

    /**
     * Accesseur du nom de l'objet.
     * @return Le nom de l'item.
     */
    public String getName() { return this.aName; }

    public int getWeight() { return this.aWeight; }
    
    /**
     * Renvoie une description complète de l'item (nom, description et poids).
     * @return Une String décrivant l'item.
     */
    public String getItemDescription()
    {
        return this.aName + " : " + this.aDescription + " (" + this.aWeight + "kg)";
    }
} 