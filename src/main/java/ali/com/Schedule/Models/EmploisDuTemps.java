package ali.com.Schedule.Models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

import java.util.List;

public class EmploisDuTemps {
    @Id // Marque ce champ comme clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Stratégie de génération d'ID (autoincrement)
    private Long id; // Type de l'ID, généralement Long
    private Creneaux creneau;
    private Enseignant enseignant;
    private List<Classes> classe;
    private Matiere matiere;
}
