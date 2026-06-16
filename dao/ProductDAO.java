package Session18.dao;

import Session18.model.Product;
import Session18.utils.ConnectionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductDAO {
    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM get_all_products()";
        try (Connection conn = ConnectionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) list.add(mapResultSetToProduct(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insertProduct(Product p) {
        String sql = "CALL insert_product(?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionDB.getConnection()) {
            conn.setAutoCommit(false); // Bắt đầu Transaction
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, p.getProductName());
                pstmt.setDouble(2, p.getProductPrice());
                pstmt.setString(3, p.getProductTitle());
                pstmt.setDate(4, Date.valueOf(p.getProductCreated()));
                pstmt.setString(5, p.getProductCatalog());
                pstmt.setBoolean(6, p.isProductStatus());

                pstmt.executeUpdate();
                conn.commit(); // Commit thành công
                return true;
            } catch (SQLException e) {
                conn.rollback(); // Rollback nếu có lỗi
                System.out.println("Lỗi thêm sản phẩm: " + e.getMessage());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateProduct(Product p) {
        String sql = "CALL update_product(?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionDB.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, p.getProductId());
                pstmt.setString(2, p.getProductName());
                pstmt.setDouble(3, p.getProductPrice());
                pstmt.setString(4, p.getProductTitle());
                pstmt.setDate(5, Date.valueOf(p.getProductCreated()));
                pstmt.setString(6, p.getProductCatalog());
                pstmt.setBoolean(7, p.isProductStatus());

                pstmt.executeUpdate();
                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                System.out.println("Lỗi cập nhật sản phẩm: " + e.getMessage());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteProduct(int id) {
        String sql = "CALL delete_product(?)";
        try (Connection conn = ConnectionDB.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                System.out.println("Lỗi xóa sản phẩm: " + e.getMessage());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Product getProductById(int id) {
        String sql = "SELECT * FROM get_product_by_id(?)";
        try (Connection conn = ConnectionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapResultSetToProduct(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Product> searchProductByName(String keyword) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM search_product_by_name(?)";
        try (Connection conn = ConnectionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, keyword);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) list.add(mapResultSetToProduct(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Map<String, Integer> countProductByCatalog() {
        Map<String, Integer> stats = new HashMap<>();
        String sql = "SELECT * FROM count_product_by_catalog()";
        try (Connection conn = ConnectionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                stats.put(rs.getString("catalog_name"), rs.getInt("total_count"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stats;
    }

    private Product mapResultSetToProduct(ResultSet rs) throws SQLException {
        return new Product(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getDouble("price"),
                rs.getString("title"),
                rs.getDate("created").toLocalDate(),
                rs.getString("catalog"),
                rs.getBoolean("status")
        );
    }
}
