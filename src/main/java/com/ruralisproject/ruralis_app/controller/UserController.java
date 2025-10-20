package com.ruralisproject.ruralis_app.controller;

import com.ruralisproject.ruralis_app.dto.UserDTO;
import com.ruralisproject.ruralis_app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody UserDTO dto) {
        userService.createUser(dto);
        return ResponseEntity.ok("Usuário cadastrado com sucesso");
    }
}
