package ali.com.Schedule.Repositories;

import ali.com.Schedule.Models.Creneaux;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalTime;
import java.util.Optional;


public interface CreneauxRepository extends JpaRepository<Creneaux, Long>  {

    // Vérifier si un créneau existe avec exactement les mêmes heures
    boolean existsByHeureDebutAndHeureFin(LocalTime heureDebut, LocalTime heureFin);

    // Optionnel : trouver par heure de début (utile pour tri)
    Optional<Creneaux> findByHeureDebut(LocalTime heureDebut);
}
