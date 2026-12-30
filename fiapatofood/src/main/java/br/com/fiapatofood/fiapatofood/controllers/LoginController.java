package br.com.fiapatofood.fiapatofood.controllers;

import br.com.fiapatofood.fiapatofood.dtos.LoginRequestDTO;
import br.com.fiapatofood.fiapatofood.dtos.UpdateUsuarioDTO;
import br.com.fiapatofood.fiapatofood.repositories.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class LoginController {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/v1/login")
    public ResponseEntity<Void> validaAcesso(@RequestBody LoginRequestDTO loginRequestDTO) {
        var usuario = usuarioRepository.findByLogin(loginRequestDTO.login());
        if (usuario.isEmpty() || !usuario.get().isLoginCorrect(loginRequestDTO, passwordEncoder)){
            throw new BadCredentialsException("Credenciais invalidas");
        }

        return ResponseEntity.noContent().build();
    }

}
