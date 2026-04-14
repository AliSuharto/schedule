package ali.com.Schedule.Dtos.Request;

import lombok.Data;
import java.time.Year;

@Data
public class AnneeScolaireRequestDto {
    private Year anneeDebut;
    private Year anneeFin;
}
