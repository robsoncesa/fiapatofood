package br.com.fiapatofood.fiapatofood.dtos;

import br.com.fiapatofood.fiapatofood.entities.Usuario;

import java.time.Instant;

public record UsuarioResponseDTO(Long id, String nome, String email, String login, Usuario.TipoUsuario tipoUsuario, Instant dataAlteracao)  {
    public UsuarioResponseDTO(Usuario usuario) {
        this(usuario.getIdUsuario(), usuario.getNome(), usuario.getEmail(), usuario.getLogin(), usuario.getTipoUsuario(), usuario.getDataAlteracao());
    }
}
