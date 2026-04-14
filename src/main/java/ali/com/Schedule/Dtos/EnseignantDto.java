package ali.com.Schedule.Dtos;


import ali.com.Schedule.Dtos.Summary.MatiereSummaryDto;
import lombok.Data;
import java.util.List;

@Data
public class EnseignantDto {
    private Long id;
    private String nom;
    private String prenom;
    private List<MatiereSummaryDto> matieres; // null ou vide si pas encore attribué
}
