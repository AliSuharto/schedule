package ali.com.Schedule.Dtos;


import ali.com.Schedule.Dtos.Summary.EnseignantSummaryDto;
import lombok.Data;
import java.util.List;

@Data
public class MatiereDto {
    private Long id;
    private String nom;
    private Long volumeHeure;
    private List<EnseignantSummaryDto> enseignants; // null ou vide si pas encore attribué
}
