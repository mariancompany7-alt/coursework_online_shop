package ua.smachnobox.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.smachnobox.model.Ingredient;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
}
