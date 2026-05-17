package com.sanjeev.ecommerce.product.repository;

import com.sanjeev.ecommerce.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
