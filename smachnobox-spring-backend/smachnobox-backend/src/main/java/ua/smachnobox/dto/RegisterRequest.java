package ua.smachnobox.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import ua.smachnobox.model.Address;
import ua.smachnobox.model.enums.Role;

import java.util.List;

public record RegisterRequest(
    @JsonProperty("full_name") String fullName,
    String email,
    String phone,
    String password,
    @JsonProperty("password_hash") String passwordHash,
    Role role,
    List<Address> addresses
) {
    public String resolvePassword() {
        return (password != null && !password.isBlank()) ? password : passwordHash;
    }
}
