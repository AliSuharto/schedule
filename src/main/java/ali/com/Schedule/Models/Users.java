package ali.com.Schedule.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Users {
    @Id // Marque ce champ comme clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Stratégie de génération d'ID (autoincrement)
    private Long id; // Type de l'ID, généralement Long
    private String nom;
    private String prenom;
    private String pseudo;
    private String mail;
    @Enumerated(EnumType.STRING) // Stocke le nom du rôle (ex: "ADMIN") au lieu d'un index numérique
    @Column(length = 20)
    private RoleType role;

    @OneToMany
    private List<Salles> salles;
}

