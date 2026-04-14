package ali.com.Schedule.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.Year;

@Data
@Entity

public class AnneeScolaire {
    @Id // Marque ce champ comme clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Stratégie de génération d'ID (autoincrement)
    private Long id; // Type de l'ID, généralement Long
    private Year anneeDebut;
    private Year anneeFin;
}
