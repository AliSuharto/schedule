package ali.com.Schedule.Dtos.Request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PeriodeAcademiqueRequestDto {
    private String nom;
    private LocalDate dateDebut;
    private LocalDate dateFin;
}
