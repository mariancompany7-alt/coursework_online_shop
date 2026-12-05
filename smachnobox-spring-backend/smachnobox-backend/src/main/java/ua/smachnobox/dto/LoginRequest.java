package ua.smachnobox.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LoginRequest(
    String email,
    String phone,
    String password,
    @JsonProperty("password_hash") String passwordHash
) {
    public String resolvePassword() {
        return (password != null && !password.isBlank()) ? password : passwordHash;
    }
}
