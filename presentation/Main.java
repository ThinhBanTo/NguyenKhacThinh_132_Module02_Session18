package Session18.presentation;

import Session18.business.ProductBusiness;
import Session18.model.Product;
import Session18.utils.InputUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Main {
    private static final ProductBusiness business = new ProductBusiness();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n********************PRODUCT MANAGEMENT****************");
            System.out.println("1. Danh sách sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên sản phẩm");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Thống kê số lượng sản phẩm theo danh mục");
            System.out.println("8. Thoát");

            int choice = (int) InputUtils.inputDouble("Chọn chức năng: ");
            switch (choice) {
                case 1: displayProducts(business.getAllProducts()); break;
                case 2: handleAdd(); break;
                case 3: handleUpdate(); break;
                case 4: handleDelete(); break;
                case 5: handleSearch(); break;
                case 6: displayProducts(business.getProductsSortedByPriceAsc()); break;
                case 7: handleStatistics(); break;
                case 8:
                    System.out.println("Chương trình kết thúc!");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    private static void handleAdd() {
        System.out.println("--- Thêm Sản Phẩm ---");
        Product p = inputProductData();
        if (business.addProduct(p)) {
            System.out.println("Thêm thành công!");
        }
    }

    private static void handleUpdate() {
        System.out.println("--- Cập Nhật Sản Phẩm ---");
        int id = (int) InputUtils.inputDouble("Nhập Mã sản phẩm cần cập nhật: ");
        Product p = inputProductData();
        if (business.updateProduct(id, p)) {
            System.out.println("Cập nhật thành công!");
        }
    }

    private static void handleDelete() {
        System.out.println("--- Xóa Sản Phẩm ---");
        int id = (int) InputUtils.inputDouble("Nhập Mã sản phẩm cần xóa: ");
        if (business.deleteProduct(id)) {
            System.out.println("Xóa thành công!");
        }
    }

    private static void handleSearch() {
        String keyword = InputUtils.inputString("Nhập tên sản phẩm cần tìm: ");
        displayProducts(business.searchProductByName(keyword));
    }

    private static void handleStatistics() {
        Map<String, Integer> stats = business.getStatisticsByCatalog();
        System.out.println("\n--- Thống Kê Theo Danh Mục ---");
        if (stats.isEmpty()) {
            System.out.println("Chưa có dữ liệu.");
        } else {
            stats.forEach((catalog, count) ->
                    System.out.println("Danh mục: " + catalog + " | Số lượng: " + count));
        }
    }

    private static Product inputProductData() {
        String name = InputUtils.inputString("Nhập Tên sản phẩm: ");
        double price = InputUtils.inputDouble("Nhập Giá (phải > 0): ");
        String title = InputUtils.inputString("Nhập Tiêu đề: ");
        LocalDate created = InputUtils.inputDate("Nhập Ngày tạo (dd/MM/yyyy): ");
        String catalog = InputUtils.inputString("Nhập Danh mục: ");
        boolean status = InputUtils.inputBoolean("Nhập Trạng thái (1: Hoạt động, 0: Ẩn): ");

        return new Product(0, name, price, title, created, catalog, status);
    }

    private static void displayProducts(List<Product> list) {
        if (list.isEmpty()) {
            System.out.println("Danh sách trống.");
        } else {
            list.forEach(System.out::println);
        }
    }
}
