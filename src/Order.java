import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private List<Product> products;

    public Order(String orderId) {
        this.orderId = orderId;
        this.products = new ArrayList<>();
    }

    public String getOrderId() {
        return orderId;
    }

    // Thêm sản phẩm vào đơn
    public void addProduct(Product product) {
        this.products.add(product);
    }

    // Tính tổng tiền bằng vòng lặp foreach
    public double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    public void printOrderDetails() {
        System.out.println("\n--- CHI TIẾT ĐƠN HÀNG: " + orderId + " ---");
        if (products.isEmpty()) {
            System.out.println("Đơn hàng chưa có sản phẩm nào.");
            return;
        }
        for (Product p : products) {
            System.out.println("- " + p.toString());
        }
        System.out.println("------------------------------------");
        System.out.println("TỔNG TIỀN: " + String.format("%,.0f VNĐ", calculateTotal()));
    }
}

