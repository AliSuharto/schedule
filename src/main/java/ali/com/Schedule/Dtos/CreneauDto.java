package ali.com.Schedule.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreneauDto {

    private Long id;
    private String nom;      // ex: "7h-8h" ou "8h30-10h"
    private long duree;      // en heures (entier)
    private LocalTime heureDebut;
    private LocalTime heureFin;
}
