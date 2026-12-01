package kh.edu.istad.restful_api.repository;

import kh.edu.istad.restful_api.model.Business;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BusinessRepository extends JpaRepository<Business, UUID> {
}
