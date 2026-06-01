import java.util.ArrayList;
import java.util.List;

// --- LỚP SẢN PHẨM ---
class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        if (price <= 0) {
            throw new InvalidPriceException("Giá của sản phẩm '" + name + "' phải lớn hơn 0!");
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price <= 0) throw new InvalidPriceException("Giá sản phẩm phải lớn hơn 0!");
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Tên: %-20s | Giá: %,.0f VNĐ", id, name, price);
    }
}

