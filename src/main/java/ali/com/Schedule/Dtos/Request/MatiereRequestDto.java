package ali.com.Schedule.Dtos.Request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MatiereRequestDto {
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;
    private Long volumeHeure;
}
