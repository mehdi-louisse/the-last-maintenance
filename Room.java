import java.util.HashMap;
import java.util.Set;

/**
 * Classe Room - un lieu du jeu.
 * Cette classe gère les sorties de la pièce et les items qu'elle contient.
 * * @author Mehdi
 * @version 2026.04.12
 */
public class Room
{
    private String aDescription;
    private HashMap<String, Room> aExits;
    private String aImageName;
    private HashMap<String, Item> aItems;
    private ItemList aItemsInRoom;

    /**
     * Crée une pièce décrite par "pDescription" avec une image associée.
     * @param pDescription La description de la pièce.
     * @param pImage Le nom du fichier image.
     */
    public Room(final String pDescription, final String pImage)
    {
        this.aDescription = pDescription;
        this.aExits = new HashMap<>();
        this.aImageName = pImage;
        this.aItems = new HashMap<>();
        this.aItemsInRoom = new ItemList();
    } // Room()

    /**
     * Ajoute un item dans la pièce.
     * @param pItem L'item à ajouter.
     */
    public void addItem(final Item pItem) {
        this.aItemsInRoom.addItem(pItem.getName(), pItem);
        this.aItems.put(pItem.getName(), pItem);
    }// addItem()

    /**
     * Renvoie la liste des items présents dans la pièce.
     * @return Une String listant les items.
     */
    public String getItemString() {
        if (this.aItems.isEmpty()) {
            return " aucun.";
        }
        StringBuilder vS = new StringBuilder();
        for (String vName : this.aItems.keySet()) {
            vS.append(" ").append(vName);
        }
        return vS.toString();
    }

    /**
     * Renvoie la description complète (lieu, items, sorties).
     * @return Une description détaillée de la pièce.
     */
    public String getLongDescription()
    {
        return "Vous êtes " + this.aDescription + "\n" +
               "Objets :" + this.getItemString() + "\n" +
               this.getExitString();
    } // getLongDescription()

    /**
     * Définit une sortie pour cette pièce.
     * @param pDirection La direction de la sortie.
     * @param pNeighbor La pièce voisine.
     */
    public void setExit(final String pDirection, final Room pNeighbor)
    {
        this.aExits.put(pDirection, pNeighbor);
    } // setExit()

    /**
     * Renvoie la pièce atteinte si l'on va dans la direction pDirection.
     * @param pDirection La direction demandée.
     * @return La pièce voisine ou null.
     */
    public Room getExit(final String pDirection) { return this.aExits.get(pDirection); }

    /**
     * @return Le nom de l'image de la pièce.
     */
    public String getImageName() { return this.aImageName; }

    /**
     * Renvoie la liste des directions possibles.
     */
    private String getExitString()
    {
        StringBuilder vString = new StringBuilder("Sorties :");
        for (String vS : aExits.keySet()) vString.append(" ").append(vS);
        return vString.toString();
    } // getExitString()
    
    /**
     * Renvoie un item présent dans la pièce à partir de son nom.
     * @param pName Le nom de l'objet.
     * @return L'item correspondant ou null s'il n'est pas là.
     */
    public Item getItem(final String pName) 
    {
        return this.aItems.get(pName);
    }

    public boolean isExit(final Room pRoom) 
    {
        return this.aExits.containsValue(pRoom);
    }
    
    /**
     * Retire un item de la pièce.
     * @param pName Le nom de l'objet à retirer.
     * @return L'objet retiré (pour pouvoir le donner au joueur).
     */
    public Item removeItem(final String pName) 
    {
        Item vItem = this.aItemsInRoom.removeItem(pName);
        this.aItems.remove(pName);
        return vItem;
    }
} // Room