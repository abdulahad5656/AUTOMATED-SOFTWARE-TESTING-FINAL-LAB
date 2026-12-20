
package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private final Map<String, Double> catalogue = Map.of(
            "Pen", 2.0,
            "Notebook", 5.0,
            "Backpack", 40.0,
            "Headphones", 60.0
    );

    private final Map<String, Integer> items = new HashMap<>();

    private String discountCode = "";

    public void addItem(String item, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                    "Quantity must be at least 1");
        }

        if (!catalogue.containsKey(item)) {
            throw new IllegalArgumentException("Unknown item");
        }

        int newQuantity = getQuantity(item) + quantity;

        if (newQuantity > 10) {
            throw new IllegalArgumentException(
                    "Maximum quantity is 10");
        }

        items.put(item, newQuantity);
    }

    public void removeItem(String item) {
        items.remove(item);
    }

    public boolean containsItem(String item) {
        return items.containsKey(item);
    }

    public int getQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    public double getSubtotal() {

        double subtotal = 0;

        for (String item : items.keySet()) {
            subtotal += catalogue.get(item) * items.get(item);
        }

        return subtotal;
    }

    public void applyDiscount(String code) {

        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }

        discountCode = code;
    }

    public double getDiscountedSubtotal() {

        double subtotal = getSubtotal();

        if (discountCode.equals("SAVE10")) {
            return subtotal * 0.90;
        }

        if (discountCode.equals("SAVE20") && subtotal >= 100) {
            return subtotal * 0.80;
        }

        return subtotal;
    }

    public double getShipping() {

        if (items.isEmpty()) {
            return 0.0;
        }

        if (getDiscountedSubtotal() >= 50) {
            return 0.0;
        }

        return 5.0;
    }

    public double getTotal() {
        return getDiscountedSubtotal() + getShipping();
    }
}
