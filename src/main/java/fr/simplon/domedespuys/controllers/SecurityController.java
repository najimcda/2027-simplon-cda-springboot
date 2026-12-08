package fr.simplon.domedespuys.controllers;

import fr.simplon.domedespuys.dto.JwtTokenResponse;
import fr.simplon.domedespuys.dto.LoginDTO;
import fr.simplon.domedespuys.services.JwtAuthenticationService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class SecurityController {

    private JwtAuthenticationService jwtAuthenticationService;


    @PostMapping("/login")
    public JwtTokenResponse login(@Valid @RequestBody LoginDTO dto) {
        return jwtAuthenticationService.authenticate(dto);
    }
}