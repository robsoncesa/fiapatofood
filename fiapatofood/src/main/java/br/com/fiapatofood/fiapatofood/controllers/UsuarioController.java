package br.com.fiapatofood.fiapatofood.controllers;

import br.com.fiapatofood.fiapatofood.dtos.*;
import br.com.fiapatofood.fiapatofood.entities.Endereco;
import br.com.fiapatofood.fiapatofood.entities.Usuario;
import br.com.fiapatofood.fiapatofood.repositories.UsuarioRepository;
import br.com.fiapatofood.fiapatofood.services.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/usuarios")
public class UsuarioController {
    private UsuarioService usuarioService;

    private final UsuarioRepository usuarioRepository;

    private final PasswordEncoder passwordEncoder;
    public UsuarioController(UsuarioService usuarioService,
                             UsuarioRepository usuarioRepository, PasswordEncoder  passwordEncoder) {
        this.usuarioService = usuarioService;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping
    public ResponseEntity<Usuario> createUsuario(
            @RequestBody CreateUsuarioDTO createUsuarioDto) {
        var usuario = new Usuario();
        usuario.setNome(createUsuarioDto.nome());
        usuario.setEmail(createUsuarioDto.email());
        usuario.setLogin(createUsuarioDto.login());

        usuario.setSenha(passwordEncoder.encode(createUsuarioDto.senha()));
        usuario.setTipoUsuario(createUsuarioDto.tipoUsuario());
        usuarioRepository.save(usuario);

        return ResponseEntity.ok().build();
        //var usuarioId = usuarioService.createUsuario(createUsuarioDto);

        //return ResponseEntity.created(URI.create("/v1/usuarios/" + usuarioId)).build();
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<UsuarioResponseDTO> getUsuarioById(@PathVariable("usuarioId") long usuarioId) {

        var usuario = usuarioService.getUsuarioById(usuarioId);

        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listUsuario() {
        var usuarios = usuarioService.listUsuarios();

        return ResponseEntity.ok(usuarios);
    }

    //    @GetMapping("/{usuarioId}/enderecos")
    @GetMapping("/nome")
    public ResponseEntity<List<UsuarioResponseDTO>> findUsuariosbynome(
            @RequestParam("nome") String nome
    ){
        var usuarios = usuarioService.findUsuariosbynome(nome);

        return ResponseEntity.ok(usuarios);

    }

    @PutMapping("/update/{usuarioId}")
    public ResponseEntity<Void> updateUsuarioById(@PathVariable("usuarioId") long usuarioId,
                                               @RequestBody UpdateUsuarioDTO updateUsuarioDto) {
        usuarioService.updateUsuarioById(usuarioId, updateUsuarioDto);
        return ResponseEntity.noContent().build();
    }


    @DeleteMapping("/delete/{usuarioId}")
    public ResponseEntity<Void> deleteById(@PathVariable("usuarioId") long usuarioId) {
        usuarioService.deleteById(usuarioId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{usuarioId}/enderecos")
    public ResponseEntity<Void> createEndereco(@PathVariable("usuarioId") long usuarioId,
                                               @RequestBody CreateEnderecoDTO createEnderecoDTO) {

        usuarioService.createEndereco(usuarioId, createEnderecoDTO);

        return ResponseEntity.ok().build();
    }


    @GetMapping("/{usuarioId}/enderecos")
    public ResponseEntity<List<EnderecoResponseDTO>> listEnderecos(@PathVariable("usuarioId") long usuarioId) {

        var enderecos = usuarioService.findEnderecos(usuarioId)
                .stream()
                .map(end -> new EnderecoResponseDTO(end.getIdEndereco(), end.getRua(), end.getNumero(), end.getComplemento(), end.getCidade(), end.getEstado(), end.getCep()))
                .toList();

        return ResponseEntity.ok(enderecos);
    }

}
