import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    // 1. Quản lý danh sách sản phẩm bằng List (ArrayList)
    private static final List<Product> productList = new ArrayList<>();

    // 2. Quản lý đơn hàng bằng Map (HashMap cho tốc độ truy xuất O(1))
    private static final Map<String, Order> orderMap = new HashMap<>();

    public static void main(String[] args) {
        // Nạp dữ liệu giả lập (Mock Data)
        try {
            productList.add(new Product(69, "Bàn phím cơ Razer", 3500000));
            productList.add(new Product(102, "Chuột Logitech G", 1200000));
            productList.add(new Product(99, "Màn hình Dell", 6000000));
        } catch (InvalidPriceException e) {
            System.err.println("Lỗi nạp dữ liệu ban đầu: " + e.getMessage());
        }

        while (true) {
            System.out.println("\n========= HỆ THỐNG QUẢN LÝ CỬA HÀNG =========");
            System.out.println("1. Hiển thị danh sách sản phẩm");
            System.out.println("2. Thêm sản phẩm mới");
            System.out.println("3. Xóa sản phẩm theo ID");
            System.out.println("4. Tạo đơn hàng mới & Thêm sản phẩm");
            System.out.println("5. Tra cứu và thanh toán đơn hàng");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            String choiceStr = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1:
                    displayProducts();
                    break;
                case 2:
                    addNewProduct();
                    break;
                case 3:
                    deleteProduct();
                    break;
                case 4:
                    createAndFillOrder();
                    break;
                case 5:
                    viewOrderDetails();
                    break;
                case 0:
                    System.out.println("Đã đóng hệ thống!");
                    return;
                default:
                    System.err.println("Chức năng không tồn tại!");
            }
        }
    }


    private static void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("Kho hàng đang trống.");
            return;
        }
        System.out.println("\n--- DANH SÁCH SẢN PHẨM TRONG KHO ---");
        for (Product p : productList) {
            System.out.println(p.toString());
        }
    }

    private static void addNewProduct() {
        try {
            System.out.print("Nhập ID sản phẩm: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Nhập tên sản phẩm: ");
            String name = scanner.nextLine().trim();

            System.out.print("Nhập giá tiền: ");
            double price = Double.parseDouble(scanner.nextLine().trim());

            Product newProduct = new Product(id, name, price);
            productList.add(newProduct);
            System.out.println("=> Thêm sản phẩm thành công!");

        } catch (NumberFormatException e) {
            System.err.println("Lỗi: Định dạng số không hợp lệ!");
        } catch (InvalidPriceException e) {
            System.err.println("Lỗi nghiệp vụ: " + e.getMessage());
        } finally {
            System.out.println("[Log] Đã kết thúc tiến trình thêm sản phẩm.");
        }
    }

    private static void deleteProduct() {
        try {
            System.out.print("Nhập ID sản phẩm cần xóa: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            boolean removed = false;
            Iterator<Product> iterator = productList.iterator();
            while (iterator.hasNext()) {
                if (iterator.next().getId() == id) {
                    iterator.remove();
                    removed = true;
                    break;
                }
            }

            if (!removed) {
                throw new ProductNotFoundException("Không tìm thấy sản phẩm có ID: " + id);
            }
            System.out.println("=> Đã xóa sản phẩm thành công!");

        } catch (NumberFormatException e) {
            System.err.println("Lỗi: ID phải là một số nguyên!");
        } catch (ProductNotFoundException e) {
            System.err.println("Lỗi nghiệp vụ: " + e.getMessage());
        }
    }

    private static void createAndFillOrder() {
        System.out.print("Nhập mã đơn hàng mới (VD: ORD-01): ");
        String orderId = scanner.nextLine().trim().toUpperCase();

        if (orderMap.containsKey(orderId)) {
            System.err.println("Lỗi: Mã đơn hàng này đã tồn tại!");
            return;
        }

        Order newOrder = new Order(orderId);

        System.out.println("--- THÊM SẢN PHẨM VÀO ĐƠN (Nhập ID sản phẩm, gõ -1 để kết thúc) ---");
        while (true) {
            try {
                System.out.print("Nhập ID sản phẩm: ");
                int pid = Integer.parseInt(scanner.nextLine().trim());

                if (pid == -1) break;

                Product foundProduct = findProductById(pid);
                if (foundProduct == null) {
                    throw new ProductNotFoundException("Sản phẩm ID " + pid + " không tồn tại trong kho!");
                }

                newOrder.addProduct(foundProduct);
                System.out.println(" -> Đã thêm: " + foundProduct.getName());

            } catch (NumberFormatException e) {
                System.err.println("Lỗi: Vui lòng nhập số!");
            } catch (ProductNotFoundException e) {
                System.err.println(e.getMessage());
            }
        }


        orderMap.put(orderId, newOrder);
        System.out.println("=> Đã lưu thành công đơn hàng " + orderId);
    }

    private static void viewOrderDetails() {
        System.out.print("Nhập mã đơn hàng cần tra cứu: ");
        String searchId = scanner.nextLine().trim().toUpperCase();

        try {
            Order order = orderMap.get(searchId);

            if (order == null) {
                throw new OrderNotFoundException("Hệ thống không ghi nhận đơn hàng mã: " + searchId);
            }

            order.printOrderDetails();

        } catch (OrderNotFoundException e) {
            System.err.println("Lỗi nghiệp vụ: " + e.getMessage());
        }
    }

    private static Product findProductById(int id) {
        for (Product p : productList) {
            if (p.getId() == id) return p;
        }
        return null;
    }
}