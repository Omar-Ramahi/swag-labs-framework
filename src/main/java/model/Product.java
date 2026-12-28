package model;

public final class Product {
    private final String name;
    private final double price;

    public Product(String name, double price) {
        if (name == null || name.isBlank() || price < 0)
            throw new IllegalArgumentException("Product name must not be empty and price must not be negative");
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " ($" + String.format(java.util.Locale.US, "%.2f", price) + ")";
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Product p && name.equals(p.name) && Double.compare(price, p.price) == 0;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, price);
    }
}
