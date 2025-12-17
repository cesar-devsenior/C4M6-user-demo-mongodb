package com.devsenior.cdiaz.user.model.dto;

import java.util.List;

import org.hibernate.validator.constraints.Length;

import com.devsenior.cdiaz.user.model.shared.Role;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public class UserRequest {
    @NotBlank(message = "El nombre de usuario es obligatorio")
    private String username;
    
    @NotBlank(message = "La contraseña es obligatoria")
    @Length(min = 6, message = "La contraseña debe tener mínimo 6 caracteres")
    private String password;
    
    @NotBlank(message = "El correo electrónico es obligatoria")
    @Email(message = "El correo electronico no es válido")
    private String email;
    
    @NotEmpty(message = "La lista de roles no puede estar vacía")
    private List<Role> roles;

    private String avatar;

    @JsonProperty("color_theme")
    private String colorTheme;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getColorTheme() {
        return colorTheme;
    }

    public void setColorTheme(String colorTheme) {
        this.colorTheme = colorTheme;
    }

}
