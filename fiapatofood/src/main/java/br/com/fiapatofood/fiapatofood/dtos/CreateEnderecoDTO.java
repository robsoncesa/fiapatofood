package br.com.fiapatofood.fiapatofood.dtos;

import br.com.fiapatofood.fiapatofood.entities.Usuario;

import java.time.Instant;

public record CreateEnderecoDTO(String rua, String numero, String complemento, String cidade, String estado, String cep) {
}
