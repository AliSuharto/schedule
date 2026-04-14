package ali.com.Schedule.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Salles {
    @Id // Marque ce champ comme clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Stratégie de génération d'ID (autoincrement)
    private Long id; // Type de l'ID, généralement Long
    private String nom;
    private Long capaciteMax; // Capacite maximale d'acceuil de la salle de classe

    @ManyToOne
    @JoinColumn(name = "type_salle_id")
    private TypeSalle type; // Type de la salle de classe, salle de TP ou laboratoire ou autres

    @OneToOne(cascade = CascadeType.ALL)
    private Localisation localisation;

    private LocalDate creationDate;

    @ManyToOne
    private Users user;    //Utilisateur qui a creer cette salle

}

