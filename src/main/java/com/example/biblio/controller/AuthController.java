package com.example.biblio.controller;

import com.example.biblio.dto.AuthRequestDTO;
import com.example.biblio.dto.AuthResponseDTO;
import com.example.biblio.entity.Usuario;
import com.example.biblio.repository.UsuarioRepository;
import com.example.biblio.service.UsuarioService;
import com.example.biblio.security.JwtUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UsuarioService usuarioService;
    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder encoder;
    private final JwtUtils jwtUtils;

    public AuthController(UsuarioService usuarioService, UsuarioRepository usuarioRepo, PasswordEncoder encoder, JwtUtils jwtUtils) {
        this.usuarioService = usuarioService;
        this.usuarioRepo = usuarioRepo;
        this.encoder = encoder;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequestDTO dto){
        Usuario u = usuarioService.create(dto.getEmail(), dto.getEmail(), dto.getSenha());
        String token = jwtUtils.generateToken(u.getEmail());
        return ResponseEntity.ok(new AuthResponseDTO(token));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequestDTO dto){
        var opt = usuarioRepo.findByEmail(dto.getEmail());
        if(opt.isEmpty() || !encoder.matches(dto.getSenha(), opt.get().getSenhaHash())){
            return ResponseEntity.status(401).body("Credenciais inválidas");
        }
        String token = jwtUtils.generateToken(opt.get().getEmail());
        return ResponseEntity.ok(new AuthResponseDTO(token));
    }
}
