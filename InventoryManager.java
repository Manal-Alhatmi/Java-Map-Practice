import java.util.HashMap;
import java.util.Map;

class InventoryManager {
    private Map<String, Integer> inventory = new HashMap<>();

    public InventoryManager() {
        inventory.put("Apples", 50);
        inventory.put("Oranges", 30);
    }

    public void restockItem(String itemName, int quantityToAdd) {
        int currentStock = inventory.getOrDefault(itemName, 0);
        inventory.put(itemName, currentStock + quantityToAdd);
        }

    public Map<String, Integer> getInventory() {
        return inventory;
    }
}