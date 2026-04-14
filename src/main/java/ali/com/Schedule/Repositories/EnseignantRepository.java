package ali.com.Schedule.Repositories;

import ali.com.Schedule.Models.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {

    // Vérifie existence par nom ET prénom (insensible à la casse)
    Optional<Enseignant> findByNomIgnoreCaseAndPrenomIgnoreCase(String nom, String prenom);

    // Charge les matieres en même temps
    @Query("SELECT e FROM Enseignant e LEFT JOIN FETCH e.matieres")
    List<Enseignant> findAllWithMatieres();

    @Query("SELECT e FROM Enseignant e LEFT JOIN FETCH e.matieres WHERE e.id = :id")
    Optional<Enseignant> findByIdWithMatieres(Long id);

    // Vérifie unicité sauf lui-même (pour update)
    boolean existsByNomIgnoreCaseAndPrenomIgnoreCaseAndIdNot(String nom, String prenom, Long id);
}

