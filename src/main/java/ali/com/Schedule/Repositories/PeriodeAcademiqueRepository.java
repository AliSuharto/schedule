package ali.com.Schedule.Repositories;


import ali.com.Schedule.Models.PeriodeAcademique;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface PeriodeAcademiqueRepository extends JpaRepository<PeriodeAcademique, Long> {

    boolean existsByNom(String nom);

    Optional<PeriodeAcademique> findByNom(String nom);
}