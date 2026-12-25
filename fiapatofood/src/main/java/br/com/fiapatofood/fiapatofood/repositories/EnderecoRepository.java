package br.com.fiapatofood.fiapatofood.repositories;

import br.com.fiapatofood.fiapatofood.entities.Endereco;
import br.com.fiapatofood.fiapatofood.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnderecoRepository  extends JpaRepository<Endereco, Long> {
}
