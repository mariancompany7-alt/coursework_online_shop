package ua.smachnobox.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.smachnobox.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByPhone(String phone);
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
}
