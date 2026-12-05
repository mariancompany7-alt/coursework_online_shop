package ua.smachnobox.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.smachnobox.model.Box;

public interface BoxRepository extends JpaRepository<Box, Long> {
}
