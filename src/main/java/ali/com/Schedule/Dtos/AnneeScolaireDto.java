package ali.com.Schedule.Dtos;

import lombok.Data;
import java.time.Year;

@Data
public class AnneeScolaireDto {
    private Long id;
    private Year anneeDebut;
    private Year anneeFin;
    private String libelle; // ex: "2024/2025" généré automatiquement
}
