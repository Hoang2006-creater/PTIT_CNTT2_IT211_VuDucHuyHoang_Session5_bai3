package com.re.session5_bai3.repository;

import com.re.session5_bai3.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
