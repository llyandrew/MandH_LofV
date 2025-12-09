package inventory;

/*
inventory management for heroes and monsters
*/

import java.util.*;

public class Inventory {
    private List<String> items;

    public Inventory() {
        items = new ArrayList<>();
    }

    public void addItem(String item) {
        items.add(item);
    }

    public boolean removeItem(String item) {
        return items.remove(item);
    }

    public boolean hasItem(String item) {
        return items.contains(item);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void displayItems() {
        if (items.isEmpty()) {
            System.out.println("   (empty)");
        } else {
            for (String item : items) {
                System.out.println("   • " + item);
            }
        }
    }

    public List<String> getItems() {
        return items;
    }
}
