package kh.edu.istad.restful_api.repository;

import kh.edu.istad.restful_api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
}
