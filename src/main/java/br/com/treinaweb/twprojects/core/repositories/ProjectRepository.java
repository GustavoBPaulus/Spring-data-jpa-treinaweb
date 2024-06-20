package br.com.treinaweb.twprojects.core.repositories;

import br.com.treinaweb.twprojects.core.models.Project;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    /*por padrão no caso do relacionamento, Project com client teria um select de client
para cada projeto, o que não é performático, colocando o @EntityGraph(attributePaths = "client")
é feito um join retornando a position já junto no findall, o mesmo acontece para manager

 */
    @EntityGraph(attributePaths = {"client", "manager"})
    List<Project> findAll();

    @EntityGraph(attributePaths = {"client", "manager", "team", "team.position"})
    Optional<Project> findById(Long id);
}
