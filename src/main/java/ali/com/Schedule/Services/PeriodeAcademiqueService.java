package ali.com.Schedule.Services;


import ali.com.Schedule.Dtos.PeriodeAcademiqueDto;
import ali.com.Schedule.Dtos.Request.PeriodeAcademiqueRequestDto;
import ali.com.Schedule.Models.PeriodeAcademique;
import ali.com.Schedule.Repositories.PeriodeAcademiqueRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PeriodeAcademiqueService {

    private final PeriodeAcademiqueRepository periodeRepository;

    // ─── CREATE ───────────────────────────────────────────────
    public PeriodeAcademiqueDto create(PeriodeAcademiqueRequestDto dto) {
        String nomNormalise = dto.getNom().trim();

        // Unicité du nom
        periodeRepository.findByNomIgnoreCase(nomNormalise).ifPresent(existing -> {
            throw new IllegalArgumentException(
                    "Une période académique avec le nom '" + nomNormalise + "' existe déjà."
            );
        });

        // Validation des dates
        validerDates(dto.getDateDebut(), dto.getDateFin());

        PeriodeAcademique periode = new PeriodeAcademique();
        periode.setNom(nomNormalise);
        periode.setDateDebut(dto.getDateDebut());
        periode.setDateFin(dto.getDateFin());

        periodeRepository.save(periode);

        return toDto(periode);
    }

    // ─── GET ALL ──────────────────────────────────────────────
    public List<PeriodeAcademiqueDto> getAll() {
        return periodeRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // ─── GET BY ID ────────────────────────────────────────────
    public PeriodeAcademiqueDto getById(Long id) {
        PeriodeAcademique periode = periodeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Période académique non trouvée avec l'id : " + id));
        return toDto(periode);
    }

    // ─── UPDATE ───────────────────────────────────────────────
    public PeriodeAcademiqueDto update(Long id, PeriodeAcademiqueRequestDto dto) {
        PeriodeAcademique periode = periodeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Période académique non trouvée avec l'id : " + id));

        String nomNormalise = dto.getNom().trim();

        // Unicité sauf elle-même
        if (periodeRepository.existsByNomIgnoreCaseAndIdNot(nomNormalise, id)) {
            throw new IllegalArgumentException(
                    "Une période académique avec le nom '" + nomNormalise + "' existe déjà."
            );
        }

        // Validation des dates
        validerDates(dto.getDateDebut(), dto.getDateFin());

        periode.setNom(nomNormalise);
        periode.setDateDebut(dto.getDateDebut());
        periode.setDateFin(dto.getDateFin());

        periodeRepository.save(periode);

        return toDto(periode);
    }

    // ─── DELETE ───────────────────────────────────────────────
    public void delete(Long id) {
        if (!periodeRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Période académique non trouvée avec l'id : " + id);
        }
        periodeRepository.deleteById(id);
    }

    // ─── VALIDATION DATES ─────────────────────────────────────
    private void validerDates(LocalDate dateDebut, LocalDate dateFin) {
        if (dateDebut == null || dateFin == null) {
            throw new IllegalArgumentException(
                    "Les dates de début et de fin sont obligatoires."
            );
        }
        if (!dateFin.isAfter(dateDebut)) {
            throw new IllegalArgumentException(
                    "La date de fin doit être après la date de début."
            );
        }
    }

    // ─── MAPPER entité → DTO ──────────────────────────────────
    private PeriodeAcademiqueDto toDto(PeriodeAcademique periode) {
        PeriodeAcademiqueDto dto = new PeriodeAcademiqueDto();
        dto.setId(periode.getId());
        dto.setNom(periode.getNom());
        dto.setDateDebut(periode.getDateDebut());
        dto.setDateFin(periode.getDateFin());
        return dto;
    }
}
