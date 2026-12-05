package ua.smachnobox.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.smachnobox.dto.BoxRequest;
import ua.smachnobox.model.Box;
import ua.smachnobox.model.Ingredient;
import ua.smachnobox.repository.BoxRepository;
import ua.smachnobox.repository.IngredientRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/boxes")
public class BoxController {

    private final BoxRepository boxRepository;
    private final IngredientRepository ingredientRepository;

    public BoxController(BoxRepository boxRepository, IngredientRepository ingredientRepository) {
        this.boxRepository = boxRepository;
        this.ingredientRepository = ingredientRepository;
    }

    @GetMapping
    public ResponseEntity<List<Box>> getAllBoxes() {
        return ResponseEntity.ok(boxRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Box> createBox(@RequestBody BoxRequest req) {
        Box box = new Box();
        applyRequest(box, req);
        return ResponseEntity.status(HttpStatus.CREATED).body(boxRepository.save(box));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBox(@PathVariable Long id, @RequestBody BoxRequest req) {
        Box box = boxRepository.findById(id).orElse(null);
        if (box == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Бокс не знайдено"));
        }
        applyRequest(box, req);
        return ResponseEntity.ok(boxRepository.save(box));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBox(@PathVariable Long id) {
        if (!boxRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Бокс не знайдено"));
        }
        boxRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Бокс успішно видалено"));
    }

    private void applyRequest(Box box, BoxRequest req) {
        if (req.title() != null) box.setTitle(req.title());
        if (req.description() != null) box.setDescription(req.description());
        if (req.price() != null) box.setPrice(req.price());
        if (req.imageUrl() != null) box.setImageUrl(req.imageUrl());
        if (req.tags() != null) box.setTags(req.tags());
        if (req.ingredients() != null) {
            List<Ingredient> found = ingredientRepository.findAllById(req.ingredients());
            box.setIngredients(found);
        }
    }
}
