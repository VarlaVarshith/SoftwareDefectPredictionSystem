 import java.util.*;
class Item {
    public String id, name;
    public double price;
    public Item(String id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;   
    
    }
}

class ShoppingCart {
    private ArrayList<Item> items;
    private Map<String, Integer> quantities;
    private double total;

    public ShoppingCart() {
        items = new ArrayList<>();
        quantities = new HashMap<>();
        total = 0.0;
    }

    public void addItem(Item item) {
        if (quantities.containsKey(item.id)) {
            int quantity = quantities.get(item.id);
            quantities.put(item.id, quantity + 1);
        } else {
            items.add(item);
            quantities.put(item.id, 1);
        }
        total += item.price;
    }

    public void removeItem(Item item) {
        if (!quantities.containsKey(item)) {
            return;
        }
        int quantity = quantities.get(item);
        if (quantity > 1) {
            quantities.put(item.id, quantity - 1);
        } else {
            items.remove(item);
            quantities.remove(item.id);
        }
        total -= item.price;
    }

    public void displayTotal() {
        System.out.println("The total price of the items in the cart is: $" + total);
    }
}

// A class to test the shopping cart system
class ShoppingCartTest {
    public static void main(String[] args) {
        Item item1 = new Item("001", "Laptop", 100);
        Item item2 = new Item("002", "Mouse", 25);
        Item item3 = new Item("003", "Keyboard", 50);

        ShoppingCart cart = new ShoppingCart();

        // Add some items to the cart
        cart.addItem(item1);
        cart.addItem(item2);
        cart.addItem(item3);
        cart.addItem(item2);

        cart.displayTotal();

        cart.removeItem(item2);

        cart.displayTotal();
    }
}