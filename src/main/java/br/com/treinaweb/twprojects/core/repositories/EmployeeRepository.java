package br.com.treinaweb.twprojects.core.repositories;

import br.com.treinaweb.twprojects.core.models.Employee;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
   /*por padrão no caso do relacionamento, Employee com position teria um select de position
   para cada funcionario, o que não é performático, colocando o @EntityGraph(attributePaths = "position")
   é feito um join retornando a position já junto no findall

    */
    @EntityGraph(attributePaths = "position")
    List<Employee> findAll();

    @EntityGraph(attributePaths = {"position", "address", "projects"})
    Optional<Employee> findById(Long id);


    List<Employee> findByPositionName(String positionName);

    List<Employee> findByPositionNameNot(String positionName);

    @Query("select e from Employee e where e.position.name = 'Gerente de projetos'")
    List<Employee> findManagers();

  @Query("select e from Employee e where e.position.name <> 'Gerente de projetos'")
  List<Employee> findTeam();

  Optional<Employee> findByEmail(String email);


}
