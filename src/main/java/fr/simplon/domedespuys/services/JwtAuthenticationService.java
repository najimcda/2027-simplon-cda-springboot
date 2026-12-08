package fr.simplon.domedespuys.services;

import fr.simplon.domedespuys.config.jwt.JwtTokenUtil;
import fr.simplon.domedespuys.dto.JwtTokenResponse;
import fr.simplon.domedespuys.dto.LoginDTO;
import fr.simplon.domedespuys.entities.User;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class JwtAuthenticationService {
    private final AuthenticationManager authenticationManager;
    private final JwtTokenUtil jwtTokenUtil;
    public JwtTokenResponse authenticate(LoginDTO dto) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.username(), dto.password()));
        User user = (User) auth.getPrincipal(); // l'objet UserDetails
        return new JwtTokenResponse(jwtTokenUtil.generateAccessToken(user));
    }
}
