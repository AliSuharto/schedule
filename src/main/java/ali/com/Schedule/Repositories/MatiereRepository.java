package ali.com.Schedule.Repositories;

import ali.com.Schedule.Models.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MatiereRepository extends JpaRepository<Matiere,Long> {

    Optional<Matiere> findByNomIgnoreCase(String nom);

    // Charge les enseignants en même temps que les matières (évite le Lazy)
    @Query("SELECT m FROM Matiere m LEFT JOIN FETCH m.enseignants")
    List<Matiere> findAllWithEnseignants();

    // Pareil pour getById
    @Query("SELECT m FROM Matiere m LEFT JOIN FETCH m.enseignants WHERE m.id = :id")
    Optional<Matiere> findByIdWithEnseignants(Long id);
}
