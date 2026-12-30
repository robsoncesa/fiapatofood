package br.com.fiapatofood.fiapatofood.services;

import br.com.fiapatofood.fiapatofood.dtos.CreateEnderecoDTO;
import br.com.fiapatofood.fiapatofood.dtos.CreateUsuarioDTO;
import br.com.fiapatofood.fiapatofood.dtos.UpdateUsuarioDTO;
import br.com.fiapatofood.fiapatofood.dtos.UsuarioResponseDTO;
import br.com.fiapatofood.fiapatofood.entities.Endereco;
import br.com.fiapatofood.fiapatofood.entities.Usuario;
import br.com.fiapatofood.fiapatofood.repositories.EnderecoRepository;
import br.com.fiapatofood.fiapatofood.repositories.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.util.Objects.isNull;

@Service
public class UsuarioService {
    private UsuarioRepository usuarioRepository;

    private EnderecoRepository enderecoRepository;

    public UsuarioService(UsuarioRepository usuarioRepository, EnderecoRepository enderecoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.enderecoRepository = enderecoRepository;
    }

    public long createUsuario(CreateUsuarioDTO createUsuarioDto) {

        var entity = new Usuario(
                createUsuarioDto.nome(),
                createUsuarioDto.email(),
                createUsuarioDto.login(),
                createUsuarioDto.senha(),
                Instant.now(),
                createUsuarioDto.tipoUsuario()
        );

        var usuarioSalvo = usuarioRepository.save(entity);

        return usuarioSalvo.getIdUsuario();
    }


       public Optional<UsuarioResponseDTO> getUsuarioById(long usuarioId) {
           return usuarioRepository.findById(usuarioId)
                   .map(usuario -> new UsuarioResponseDTO(
                           usuario.getIdUsuario(),
                           usuario.getNome(),
                           usuario.getEmail(),
                           usuario.getLogin(),
                           usuario.getTipoUsuario(),
                           usuario.getDataAlteracao()
                   ));
      }

    public List<UsuarioResponseDTO> listUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioResponseDTO :: new )
                .toList();

    }

    public List<UsuarioResponseDTO> findUsuariosbynome(String nome) {
        return usuarioRepository.findByNomeContainingIgnoreCase(nome)
                .stream()
                .map(UsuarioResponseDTO :: new )
                .toList();
    }

    public void updateUsuarioById(long idUsuario,
                               UpdateUsuarioDTO updateUsuarioDto) {

        var usuarioEntity = usuarioRepository.findById(idUsuario);

        if (usuarioEntity.isPresent()) {
            var usuario = usuarioEntity.get();

            if (updateUsuarioDto.nome() != null) {
                usuario.setNome(updateUsuarioDto.nome());
            }
            if (updateUsuarioDto.login() != null) {
                usuario.setLogin(updateUsuarioDto.login());
            }
            if (updateUsuarioDto.email() != null) {
                usuario.setEmail(updateUsuarioDto.email());
            }

            if (updateUsuarioDto.tipoUsuario() != null) {
                usuario.setTipoUsuario(updateUsuarioDto.tipoUsuario());
            }

            usuarioRepository.save(usuario);
        }

    }

    public void deleteById(long idUsuario) {

        var usuarioExists = usuarioRepository.existsById(idUsuario);

        if (usuarioExists) {
            usuarioRepository.deleteById(idUsuario);
        }
    }

    public void createEndereco(long usuarioId, CreateEnderecoDTO createEnderecoDTO) {

        var usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario não existe"));

        if (isNull(usuario.getEnderecos())) {
            usuario.setEnderecos(new ArrayList<>());
        }

        var endereco = new Endereco(
                usuario,
                createEnderecoDTO.rua(),
                createEnderecoDTO.numero(),
                createEnderecoDTO.complemento(),
                createEnderecoDTO.cidade(),
                createEnderecoDTO.estado(),
                createEnderecoDTO.cep(),
                Instant.now()
        );

        var enderecoCreated = enderecoRepository.save(endereco);

    }
    public List<Endereco> findEnderecos(long usuarioId) {
        var usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario não existe"));

        return usuario.getEnderecos();
    }


}
