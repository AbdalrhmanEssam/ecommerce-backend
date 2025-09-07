package com.youtube.project.ecommerce_backend.api.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PasswordResetBody {
    @NotNull
    @NotBlank
    private String token;
    @NotNull
    @NotBlank
    private String password;
    public String getToken() {
        return token;
    }
    public void setToken(String token) {

        this.token = token;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }


}
