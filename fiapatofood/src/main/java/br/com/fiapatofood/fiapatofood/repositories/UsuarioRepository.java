package br.com.fiapatofood.fiapatofood.repositories;

import br.com.fiapatofood.fiapatofood.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    List<Usuario> findByNomeContainingIgnoreCase(String nome);

    Optional<Usuario> findByLogin(String login);
}
