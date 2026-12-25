package br.com.fiapatofood.fiapatofood.dtos;

import br.com.fiapatofood.fiapatofood.entities.Usuario;

public record CreateUsuarioDTO(String nome, String email, String login, String senha, Usuario.TipoUsuario tipoUsuario) {
}
