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
public class JourFeriee {
    @Id // Marque ce champ comme clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Stratégie de génération d'ID (autoincrement)
    private Long id; // Type de l'ID, généralement Long
    private String nom;
    private LocalDate date;
    private LocalDate dateDebut;
    private LocalDate dateFin;
}
