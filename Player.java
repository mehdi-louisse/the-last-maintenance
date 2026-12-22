import java.util.Stack;
import java.util.HashMap;

/**
 * Classe Player - Représente le joueur dans le système MODOS.
 * Gère la position actuelle, l'inventaire et l'historique des déplacements.
 * * @author Mehdi
 * @version 1.1
 */
public class Player {
    private String aName;
    private int aMovesLeft;
    private Room aCurrentRoom;
    private Stack<Room> aPreviousRooms;
    private int aMaxWeight;
    private int aCurrentWeight;
    private ItemList aInventory;

    /**
     * Constructeur de la classe Player.
     * @param pName Le nom du joueur.
     * @param pStartingRoom La salle de départ.
     */
    public Player(final String pName, final Room pStartingRoom) {
        this.aName = pName;
        this.aCurrentRoom = pStartingRoom;
        this.aPreviousRooms = new Stack<>();
        this.aInventory = new ItemList();
        this.aMaxWeight = 20; 
        this.aCurrentWeight = 0;
        this.aMovesLeft = 20;
    }
    

    public String getName() { return this.aName; }
    public int getMovesLeft() { return this.aMovesLeft; }
    public Room getCurrentRoom() { return this.aCurrentRoom; }
    public int getMaxWeight() { return this.aMaxWeight; }
    public int getCurrentWeight() { return this.aCurrentWeight; }


    public void decrementMoves() {
        this.aMovesLeft--;
    }

    public boolean isDead() {
        return this.aMovesLeft <= 0;
    }

    /**
     * Déplace le joueur dans une nouvelle salle et mémorise l'ancienne.
     */
    public void walkTo(final Room pNextRoom) {
        this.aPreviousRooms.push(this.aCurrentRoom);
        this.aCurrentRoom = pNextRoom;
    }

    /**
     * Retourne à la salle précédente si possible.
     */
    public boolean goBack() {
        if (this.aPreviousRooms.isEmpty()) {
            return false;
        }
        
        // Une trappe ne se remonte pas : il faut une porte vers la salle précédente
        if (!this.aCurrentRoom.isExit(this.aPreviousRooms.peek())) {
            return false;
        }
        this.aCurrentRoom = this.aPreviousRooms.pop();
        return true;
    }

    /**
     * Tente d'ajouter un objet à l'inventaire.
     * Vérifie la contrainte de poids comme exigé par la réingénierie.
     */
    public String take(final Item pItem) {
        if (this.aCurrentWeight + pItem.getWeight() > this.aMaxWeight) {
            return "Cet objet est trop lourd ! (Limite : " + this.aMaxWeight + "kg)";
        }
    
        this.aInventory.addItem(pItem.getName(), pItem); 
        this.aCurrentWeight += pItem.getWeight();
        
        return "Vous avez ramassé : " + pItem.getName();
    }

    /**
     * Pose un objet et le retire de la collection interne.
     */
    public Item drop(final String pItemName)
    {
        Item vItem = this.aInventory.removeItem(pItemName);
        if (vItem != null) {
            this.aCurrentWeight -= vItem.getWeight();
        }
        return vItem;
    }

     /**
     * Tente de manger un objet de l'inventaire.
     * @param pItemName Le nom de l'objet à consommer.
     */
    public String eat(final String pItemName) {
        Item vItem = this.aInventory.getItem(pItemName);
        
        if (vItem == null) {
            return "Vous n'avez pas de '" + pItemName + "' sur vous.";
        }
    
        if (pItemName.equals("cookie")) {
            this.aMaxWeight = this.aMaxWeight * 2; 
            this.aInventory.removeItem(pItemName); 
            this.aCurrentWeight -= vItem.getWeight(); 
            return "Vous avez mangé le cookie magique ! Votre force a doublé. " +
                   "Vous pouvez maintenant porter jusqu'à " + this.aMaxWeight + "kg.";
        }

        return "Vous pouvez manger ça, mais cela n'a aucun effet spécial.";
    }

    /**
     * Retourne un item spécifique sans exposer la collection.
     */
    public Item getItem(final String pItemName) {
        return this.aInventory.getItem(pItemName);
    }

    /**
     * Renvoie une description de l'inventaire du joueur.
     * Affiche le poids actuel/max et délègue la liste des noms à ItemList.
     * @return Une description de l'inventaire.
     */
    public String getInventoryString() 
    {
        if (this.aInventory.isEmpty()) {
            return "Votre inventaire est vide.";
        }

        return "Inventaire (" + this.aCurrentWeight + "/" + this.aMaxWeight + "kg) :" 
               + this.aInventory.getItemString();
    }
}