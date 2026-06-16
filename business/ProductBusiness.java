package Session18.business;

import Session18.dao.ProductDAO;
import Session18.model.Product;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductBusiness {
    private final ProductDAO productDAO = new ProductDAO();

    public List<Product> getAllProducts() {
        return productDAO.getAllProducts();
    }

    public boolean addProduct(Product p) {
        if (!validateProduct(p)) return false;

        // Tránh trùng tên
        boolean isDuplicate = productDAO.getAllProducts().stream()
                .anyMatch(existing -> existing.getProductName().equalsIgnoreCase(p.getProductName()));
        if (isDuplicate) {
            System.out.println("Lỗi: Tên sản phẩm đã tồn tại!");
            return false;
        }
        return productDAO.insertProduct(p);
    }

    public boolean updateProduct(int id, Product newData) {
        Product existing = productDAO.getProductById(id);
        if (existing == null) {
            System.out.println("Lỗi: Không tìm thấy mã sản phẩm.");
            return false;
        }
        if (!validateProduct(newData)) return false;

        // Tránh trùng tên với sản phẩm KHÁC
        boolean isDuplicate = productDAO.getAllProducts().stream()
                .anyMatch(p -> p.getProductName().equalsIgnoreCase(newData.getProductName()) && p.getProductId() != id);
        if (isDuplicate) {
            System.out.println("Lỗi: Tên sản phẩm đã tồn tại!");
            return false;
        }

        newData.setProductId(id);
        return productDAO.updateProduct(newData);
    }

    public boolean deleteProduct(int id) {
        if (productDAO.getProductById(id) == null) {
            System.out.println("Lỗi: Không tìm thấy mã sản phẩm.");
            return false;
        }
        return productDAO.deleteProduct(id);
    }

    public List<Product> searchProductByName(String keyword) {
        return productDAO.searchProductByName(keyword);
    }

    public List<Product> getProductsSortedByPriceAsc() {
        return productDAO.getAllProducts().stream()
                .sorted(Comparator.comparingDouble(Product::getProductPrice))
                .collect(Collectors.toList());
    }

    public Map<String, Integer> getStatisticsByCatalog() {
        return productDAO.countProductByCatalog();
    }

    // Logic Validate theo ràng buộc DB
    private boolean validateProduct(Product p) {
        if (p.getProductName() == null || p.getProductName().isEmpty()) {
            System.out.println("Lỗi: Tên sản phẩm không được để trống.");
            return false;
        }
        if (p.getProductPrice() <= 0) {
            System.out.println("Lỗi: Giá sản phẩm phải lớn hơn 0.");
            return false;
        }
        if (p.getProductTitle() == null || p.getProductTitle().isEmpty()) {
            System.out.println("Lỗi: Tiêu đề không được để trống.");
            return false;
        }
        if (p.getProductCatalog() == null || p.getProductCatalog().isEmpty()) {
            System.out.println("Lỗi: Danh mục không được để trống.");
            return false;
        }
        return true;
    }
}
