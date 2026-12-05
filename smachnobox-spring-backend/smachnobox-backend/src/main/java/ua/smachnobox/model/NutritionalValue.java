package ua.smachnobox.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class NutritionalValue {
    private Integer calories = 0;
    private Double protein = 0.0;
    private Double fat = 0.0;
    private Double carbs = 0.0;

    public NutritionalValue() {}

    public NutritionalValue(Integer calories, Double protein, Double fat, Double carbs) {
        this.calories = calories;
        this.protein = protein;
        this.fat = fat;
        this.carbs = carbs;
    }

    public Integer getCalories() { return calories; }
    public void setCalories(Integer calories) { this.calories = calories; }
    public Double getProtein() { return protein; }
    public void setProtein(Double protein) { this.protein = protein; }
    public Double getFat() { return fat; }
    public void setFat(Double fat) { this.fat = fat; }
    public Double getCarbs() { return carbs; }
    public void setCarbs(Double carbs) { this.carbs = carbs; }
}
