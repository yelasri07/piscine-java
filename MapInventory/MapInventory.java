import java.util.*;

public class MapInventory {
    public static int getProductPrice(Map<String, Integer> inventory, String productId) {
        if (inventory == null || !inventory.containsKey(productId)) return -1;
        return inventory.get(productId);
    }

    public static List<String> getProductIdsByPrice(Map<String, Integer> inventory, int price) {
        if (inventory == null) return null;

        List<String> result = new ArrayList<>();

        for (Map.Entry element:inventory.entrySet()) {
            String key = (String) element.getKey();
            Integer value = (Integer) element.getValue();
            if (value != null && value == price) result.add(key);
        }

        return result;
    }
}