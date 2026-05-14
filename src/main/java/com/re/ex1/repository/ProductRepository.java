package com.re.ex1.repository;

import com.re.ex1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// sửa lại
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Tìm kiếm sản phẩm theo danh mục và giá
    List<Product> findByCategoryAndPriceLessThanEqualAndPriceGreaterThan(String category, Double maxPrice, Double minPrice);
}
