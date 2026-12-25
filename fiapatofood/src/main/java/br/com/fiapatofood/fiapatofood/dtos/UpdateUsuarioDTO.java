package br.com.fiapatofood.fiapatofood.dtos;

import br.com.fiapatofood.fiapatofood.entities.Usuario;

public record UpdateUsuarioDTO(String nome, String email, String login, Usuario.TipoUsuario tipoUsuario) {
}
