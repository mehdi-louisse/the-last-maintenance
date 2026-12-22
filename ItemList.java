import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Gère une collection d'items. Cette classe est utilisée par Room et Player 
 * pour éviter la duplication de code.
 * * @author Mehdi
 */
public class ItemList {
    private Map<String, Item> aItems;

    public ItemList() {
        this.aItems = new HashMap<>();
    }

    public void addItem(final String pName, final Item pItem) {
        this.aItems.put(pName, pItem);
    }

    public Item removeItem(final String pName) {
        return this.aItems.remove(pName);
    }

    public Item getItem(final String pName) {
        return this.aItems.get(pName);
    }

    public boolean containsItem(final String pName) {
        return this.aItems.containsKey(pName);
    }

    /**
     * Retourne la liste des noms d'items séparés par des espaces.
     */
    public String getItemString() {
        if (this.aItems.isEmpty()) {
            return "";
        }
        StringBuilder vReturnString = new StringBuilder();
        for (String vItemName : this.aItems.keySet()) {
            vReturnString.append(" ").append(vItemName);
        }
        return vReturnString.toString();
    }
    
    /**
     * @return true si la liste d'items est vide.
     */
    public boolean isEmpty() {
        return this.aItems.isEmpty();
    }
}