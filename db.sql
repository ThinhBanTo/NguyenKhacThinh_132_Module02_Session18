-- Tạo bảng Product
CREATE TABLE IF NOT EXISTS product (
                                       product_id SERIAL PRIMARY KEY,
                                       product_name VARCHAR(100) NOT NULL UNIQUE,
                                       product_price FLOAT NOT NULL CHECK (product_price > 0),
                                       product_title VARCHAR(200) NOT NULL,
                                       product_created DATE NOT NULL,
                                       product_catalog VARCHAR(100) NOT NULL,
                                       product_status BOOLEAN DEFAULT TRUE
);

-- 1. Lấy tất cả thông tin sản phẩm
CREATE OR REPLACE FUNCTION get_all_products()
    RETURNS TABLE(id INT, name VARCHAR, price FLOAT, title VARCHAR, created DATE, catalog VARCHAR, status BOOLEAN)
    LANGUAGE plpgsql AS $$
BEGIN
    RETURN QUERY SELECT product_id, product_name, product_price, product_title, product_created, product_catalog, product_status
                 FROM product ORDER BY product_id;
END;
$$;

-- 2. Kiểm tra sự tồn tại của danh mục
CREATE OR REPLACE FUNCTION check_catalog_exists(p_catalog VARCHAR)
    RETURNS BOOLEAN LANGUAGE plpgsql AS $$
BEGIN
    RETURN EXISTS (SELECT 1 FROM product WHERE product_catalog = p_catalog);
END;
$$;

-- 3. Thêm mới một sản phẩm
CREATE OR REPLACE PROCEDURE insert_product(
    p_name VARCHAR, p_price FLOAT, p_title VARCHAR, p_created DATE, p_catalog VARCHAR, p_status BOOLEAN
)
    LANGUAGE plpgsql AS $$
BEGIN
    INSERT INTO product (product_name, product_price, product_title, product_created, product_catalog, product_status)
    VALUES (p_name, p_price, p_title, p_created, p_catalog, p_status);
END;
$$;

-- 4. Cập nhật một sản phẩm theo mã
CREATE OR REPLACE PROCEDURE update_product(
    p_id INT, p_name VARCHAR, p_price FLOAT, p_title VARCHAR, p_created DATE, p_catalog VARCHAR, p_status BOOLEAN
)
    LANGUAGE plpgsql AS $$
BEGIN
    UPDATE product
    SET product_name = p_name, product_price = p_price, product_title = p_title,
        product_created = p_created, product_catalog = p_catalog, product_status = p_status
    WHERE product_id = p_id;
END;
$$;

-- 5. Xóa một sản phẩm theo mã
CREATE OR REPLACE PROCEDURE delete_product(p_id INT)
    LANGUAGE plpgsql AS $$
BEGIN
    DELETE FROM product WHERE product_id = p_id;
END;
$$;

-- 6. Lấy thông tin sản phẩm theo mã
CREATE OR REPLACE FUNCTION get_product_by_id(p_id INT)
    RETURNS TABLE(id INT, name VARCHAR, price FLOAT, title VARCHAR, created DATE, catalog VARCHAR, status BOOLEAN)
    LANGUAGE plpgsql AS $$
BEGIN
    RETURN QUERY SELECT product_id, product_name, product_price, product_title, product_created, product_catalog, product_status
                 FROM product WHERE product_id = p_id;
END;
$$;

-- 7. Tìm kiếm sản phẩm theo tên (tương đối)
CREATE OR REPLACE FUNCTION search_product_by_name(p_keyword VARCHAR)
    RETURNS TABLE(id INT, name VARCHAR, price FLOAT, title VARCHAR, created DATE, catalog VARCHAR, status BOOLEAN)
    LANGUAGE plpgsql AS $$
BEGIN
    RETURN QUERY SELECT product_id, product_name, product_price, product_title, product_created, product_catalog, product_status
                 FROM product WHERE product_name ILIKE '%' || p_keyword || '%';
END;
$$;

-- 8. Thống kê số lượng sản phẩm theo danh mục
CREATE OR REPLACE FUNCTION count_product_by_catalog()
    RETURNS TABLE(catalog_name VARCHAR, total_count BIGINT)
    LANGUAGE plpgsql AS $$
BEGIN
    RETURN QUERY SELECT product_catalog::VARCHAR, COUNT(*) AS total_count
                 FROM product GROUP BY product_catalog;
END;
$$;