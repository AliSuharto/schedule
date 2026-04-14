package ali.com.Schedule.Repositories;

import ali.com.Schedule.Models.RoleType;
import ali.com.Schedule.Models.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, Long> {

    // Trouver par nom (insensible à la casse)
    List<Users> findByNomIgnoreCase(String nom);

    // Trouver par mail (unique)
    Optional<Users> findByMail(String mail);

    // Trouver tous les utilisateurs ayant un rôle donné
    List<Users> findByRole(RoleType role);

    // Vérifier si un mail existe déjà (pour éviter les doublons)
    boolean existsByMail(String mail);

    // Vérifier si un pseudo existe déjà
    boolean existsByPseudo(String pseudo);
}
