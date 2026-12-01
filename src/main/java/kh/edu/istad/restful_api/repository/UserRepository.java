package kh.edu.istad.restful_api.repository;

import kh.edu.istad.restful_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
