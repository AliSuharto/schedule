package ali.com.Schedule.Repositories;


import ali.com.Schedule.Models.PeriodeAcademique;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface PeriodeAcademiqueRepository extends JpaRepository<PeriodeAcademique, Long> {

    // Unicité par nom (insensible à la casse)
    Optional<PeriodeAcademique> findByNomIgnoreCase(String nom);

    // Vérifie unicité sauf lui-même (pour update)
    boolean existsByNomIgnoreCaseAndIdNot(String nom, Long id);
}