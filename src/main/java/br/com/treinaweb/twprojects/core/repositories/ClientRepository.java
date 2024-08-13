package br.com.treinaweb.twprojects.core.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.treinaweb.twprojects.core.models.Client;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {
     Optional<Client> findByEmail(String email);

     Optional<Client> findByEmailAndIdNot(String email, Long id);
}
