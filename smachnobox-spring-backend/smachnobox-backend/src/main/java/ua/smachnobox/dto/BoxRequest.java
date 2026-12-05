package ua.smachnobox.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

public record BoxRequest(
    String title,
    String description,
    BigDecimal price,
    @JsonProperty("image_url") String imageUrl,
    List<Long> ingredients,
    List<String> tags
) {}
