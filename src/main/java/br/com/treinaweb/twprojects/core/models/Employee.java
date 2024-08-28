package br.com.treinaweb.twprojects.core.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @ToString.Include
    private Long id;
    @Column(length = 100, nullable = false)
    private String name;
    @ToString.Include
    @Column(nullable = false, unique = true)
    private String email;
    @Column(length = 11, nullable = false, unique = true)
    private String phone;
    @Column(length = 11, nullable = false, unique = true)
    private String cpf;
    @Column(nullable = false)
    private LocalDate birthDay;
    @Column(nullable = false)
    private LocalDate hireDate;
    @Column(nullable = true, name = "resignation_date")
    private LocalDate resignationDate;
    //orphan removal, remove o address quando não tiver um  Employee relacionado
    @OneToOne(optional = false, cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Address address;
    @ManyToOne(optional = false)
    @JoinColumn(name = "position_id")
    private Position position;

    @ManyToMany(mappedBy = "team")
    private List<Project> projects;

    @Column(nullable = false)
    private String password;

}
