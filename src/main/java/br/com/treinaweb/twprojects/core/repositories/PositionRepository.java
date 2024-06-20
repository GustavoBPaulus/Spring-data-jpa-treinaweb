package br.com.treinaweb.twprojects.core.repositories;

import br.com.treinaweb.twprojects.core.models.Position;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PositionRepository extends JpaRepository<Position, Long> {
}
