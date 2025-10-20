package com.ruralisproject.ruralis_app.dto;

import lombok.Data;

@Data
public class UserDTO {
    private String username;
    private String password;
    private String email;
    private String role; // USER ou ADMIN
}
