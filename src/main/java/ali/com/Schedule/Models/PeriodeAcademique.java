package ali.com.Schedule.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class PeriodeAcademique {
    @Id // Marque ce champ comme clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Stratégie de génération d'ID (autoincrement)
    private Long id; // Type de l'ID, généralement Long
    private String nom;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Integer nombreJourOuvrable;  //
    private Integer nombreJourFeriee; //

}
// EXEMPLE

// Semestre1, semestre2, trimestre1, trimestre2, trimestre3, trimestre4
