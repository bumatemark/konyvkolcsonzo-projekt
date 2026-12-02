package hu.unideb.inf.konyvkolcsonzo.controller;

import hu.unideb.inf.konyvkolcsonzo.security.JwtService;
import hu.unideb.inf.konyvkolcsonzo.service.FelhasznaloService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.FelhasznaloDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.FelhasznaloSaveDto;
import hu.unideb.inf.konyvkolcsonzo.security.LoginRequestDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final FelhasznaloService felhasznaloService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDto request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getFelhasznalonev(), request.getJelszo())
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails);

        return ResponseEntity.ok(token);
    }

    @PostMapping("/register")
    public ResponseEntity<FelhasznaloDisplayDto> register(@Valid @RequestBody FelhasznaloSaveDto request) {
        FelhasznaloDisplayDto savedUser = felhasznaloService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }
}