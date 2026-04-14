package ali.com.Schedule.Repositories;

import ali.com.Schedule.Models.AnneeScolaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Year;

@Repository
public interface AnneeScolaireRepository extends JpaRepository<AnneeScolaire, Long> {

    // Unicité : même anneeDebut et anneeFin
    boolean existsByAnneeDebutAndAnneeFin(Year anneeDebut, Year anneeFin);

    // Unicité sauf lui-même (pour update)
    boolean existsByAnneeDebutAndAnneeFinAndIdNot(Year anneeDebut, Year anneeFin, Long id);
}
