package ali.com.Schedule.Dtos.Mapper;


import ali.com.Schedule.Dtos.CreneauDto;
import ali.com.Schedule.Models.Creneaux;

import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
public class CreneauMapper {

    public CreneauDto toDto(Creneaux creneaux) {
        CreneauDto dto = new CreneauDto();
        dto.setId(creneaux.getId());
        dto.setHeureDebut(creneaux.getHeureDebut());
        dto.setHeureFin(creneaux.getHeureFin());
        dto.setDuree(creneaux.getDureeEnHeures());

        // Génération du nom : "7h-8h" ou "8h30-10h"
        String nom = formatHeure(creneaux.getHeureDebut()) + "-" + formatHeure(creneaux.getHeureFin());
        dto.setNom(nom);

        return dto;
    }

    private String formatHeure(LocalTime time) {
        int hour = time.getHour();
        int minute = time.getMinute();

        if (minute == 0) {
            return hour + "h";
        } else {
            return hour + "h" + minute;
        }
    }

    public Creneaux toEntity(CreneauDto dto) {
        Creneaux creneaux = new Creneaux();
        creneaux.setHeureDebut(dto.getHeureDebut());
        creneaux.setHeureFin(dto.getHeureFin());
        // id sera géré par la base de données
        return creneaux;
    }
}
