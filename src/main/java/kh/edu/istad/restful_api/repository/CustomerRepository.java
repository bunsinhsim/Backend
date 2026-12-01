package kh.edu.istad.restful_api.repository;

import kh.edu.istad.restful_api.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {
}
