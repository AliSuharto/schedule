package ali.com.Schedule.Dtos.Response;


import ali.com.Schedule.Models.RoleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * DTO retourné par le controller.
 * On ne renvoie PAS le mail (données sensibles) ni des champs internes.
 * Seulement : id, nom, prenom, pseudo, role.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {
    private Long id;
    private String nom;
    private String prenom;
    private String pseudo;
    private RoleType role;
}
