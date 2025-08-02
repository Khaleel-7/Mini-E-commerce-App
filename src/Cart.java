import java.util.ArrayList;

public class Cart {
    private static ArrayList<CartItem> items = new ArrayList<>();
    

    public static void clear() {
        items.clear();
    }
    public static void addItem(String name, double price) {
        items.add(new CartItem(name, price));
    }

    public static void removeItem(String name) {
        items.removeIf(item -> item.getName().equals(name));
    }

    public static ArrayList<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    public static void clearCart() {
        items.clear();
    }

    public static double getTotalPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getPrice();
        }
        return total;
    }
}

   


