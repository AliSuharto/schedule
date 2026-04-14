package ali.com.Schedule.Services;


import ali.com.Schedule.Dtos.EnseignantDto;
import ali.com.Schedule.Dtos.Request.EnseignantRequestDto;
import ali.com.Schedule.Dtos.Summary.MatiereSummaryDto;
import ali.com.Schedule.Models.Enseignant;
import ali.com.Schedule.Models.Matiere;
import ali.com.Schedule.Repositories.EnseignantRepository;
import ali.com.Schedule.Repositories.MatiereRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnseignantService {

    private final EnseignantRepository enseignantRepository;

    // ─── CREATE ───────────────────────────────────────────────
    public EnseignantDto create(EnseignantRequestDto dto) {
        String nomNormalise    = dto.getNom().trim();
        String prenomNormalise = dto.getPrenom().trim();

        // Unicité : même nom + même prénom
        enseignantRepository.findByNomIgnoreCaseAndPrenomIgnoreCase(nomNormalise, prenomNormalise)
                .ifPresent(existing -> {
                    throw new IllegalArgumentException(
                            "Un enseignant avec le nom '" + nomNormalise +
                                    "' et le prénom '" + prenomNormalise + "' existe déjà."
                    );
                });

        Enseignant enseignant = new Enseignant();
        enseignant.setNom(nomNormalise);
        enseignant.setPrenom(prenomNormalise);

        enseignantRepository.save(enseignant);

        return toDto(enseignant);
    }

    // ─── GET ALL ──────────────────────────────────────────────
    public List<EnseignantDto> getAll() {
        return enseignantRepository.findAllWithMatieres()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // ─── GET BY ID ────────────────────────────────────────────
    public EnseignantDto getById(Long id) {
        Enseignant enseignant = enseignantRepository.findByIdWithMatieres(id)
                .orElseThrow(() -> new EntityNotFoundException("Enseignant non trouvé avec l'id : " + id));
        return toDto(enseignant);
    }

    // ─── UPDATE ───────────────────────────────────────────────
    public EnseignantDto update(Long id, EnseignantRequestDto dto) {
        // Requête 1 : charge enseignant + matieres
        Enseignant enseignant = enseignantRepository.findByIdWithMatieres(id)
                .orElseThrow(() -> new EntityNotFoundException("Enseignant non trouvé avec l'id : " + id));

        String nomNormalise    = dto.getNom().trim();
        String prenomNormalise = dto.getPrenom().trim();

        // Requête 2 : vérifie unicité sauf lui-même
        if (enseignantRepository.existsByNomIgnoreCaseAndPrenomIgnoreCaseAndIdNot(nomNormalise, prenomNormalise, id)) {
            throw new IllegalArgumentException(
                    "Un enseignant avec le nom '" + nomNormalise +
                            "' et le prénom '" + prenomNormalise + "' existe déjà."
            );
        }

        enseignant.setNom(nomNormalise);
        enseignant.setPrenom(prenomNormalise);

//        matiereRepository.save(enseignant); // UPDATE simple, entité déjà en mémoire
        enseignantRepository.save(enseignant);

        return toDto(enseignant); // matieres déjà chargées en mémoire ✅
    }

    // ─── DELETE ───────────────────────────────────────────────
    public void delete(Long id) {
        if (!enseignantRepository.existsById(id)) {
            throw new EntityNotFoundException("Enseignant non trouvé avec l'id : " + id);
        }
        enseignantRepository.deleteById(id);
    }

    // ─── MAPPER entité → DTO ──────────────────────────────────
    private EnseignantDto toDto(Enseignant enseignant) {
        EnseignantDto dto = new EnseignantDto();
        dto.setId(enseignant.getId());
        dto.setNom(enseignant.getNom());
        dto.setPrenom(enseignant.getPrenom());

        if (enseignant.getMatieres() != null) {
            List<MatiereSummaryDto> matiereDtos = enseignant.getMatieres()
                    .stream()
                    .map(this::toMatiereSummary)
                    .collect(Collectors.toList());
            dto.setMatieres(matiereDtos);
        }

        return dto;
    }

    private MatiereSummaryDto toMatiereSummary(Matiere matiere) {
        MatiereSummaryDto dto = new MatiereSummaryDto();
        dto.setId(matiere.getId());
        dto.setNom(matiere.getNom());
        dto.setVolumeHeure(matiere.getVolumeHeure());
        return dto;
    }
}
