package ali.com.Schedule.Services;

import ali.com.Schedule.Dtos.MatiereDto;
import ali.com.Schedule.Dtos.Request.MatiereRequestDto;
import ali.com.Schedule.Dtos.Summary.EnseignantSummaryDto;
import ali.com.Schedule.Models.Enseignant;
import ali.com.Schedule.Models.Matiere;
import ali.com.Schedule.Repositories.MatiereRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MatiereService {

    private final MatiereRepository matiereRepository;

    // ─── CREATE ───────────────────────────────────────────────
    // ─── CREATE ───────────────────────────────────────────────
    public MatiereDto create(MatiereRequestDto dto) {
        String nomNormalise = dto.getNom().trim();

        matiereRepository.findByNomIgnoreCase(nomNormalise).ifPresent(existing -> {
            throw new IllegalArgumentException(
                    "Une matière avec le nom '" + nomNormalise + "' existe déjà."
                    //                              ↑ nom saisi par l'utilisateur, pas celui en base
            );
        });

        Matiere matiere = new Matiere();
        matiere.setNom(nomNormalise);
        matiere.setVolumeHeure(dto.getVolumeHeure());

        return toDTO(matiereRepository.save(matiere));
    }

    // ─── GET ALL ──────────────────────────────────────────────
    // ─── GET ALL ──────────────────────────────────────────────
    public List<MatiereDto> getAll() {
        return matiereRepository.findAllWithEnseignants()  // ← ici
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // ─── GET BY ID ────────────────────────────────────────────
    public MatiereDto getById(Long id) {
        Matiere matiere = matiereRepository.findByIdWithEnseignants(id)  // ← et ici
                .orElseThrow(() -> new EntityNotFoundException("Matière non trouvée avec l'id : " + id));
        return toDTO(matiere);
    }

    // ─── UPDATE ───────────────────────────────────────────────
    // ─── UPDATE ───────────────────────────────────────────────
    public MatiereDto update(Long id, MatiereRequestDto dto) {
        Matiere matiere = matiereRepository.findByIdWithEnseignants(id)
                .orElseThrow(() -> new EntityNotFoundException("Matière non trouvée avec l'id : " + id));

        String nomNormalise = dto.getNom().trim();

        matiereRepository.findByNomIgnoreCase(nomNormalise)
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new IllegalArgumentException(
                            "Une matière avec le nom '" + nomNormalise + "' existe déjà."
                    );
                });

        matiere.setNom(nomNormalise);
        matiere.setVolumeHeure(dto.getVolumeHeure());

        matiereRepository.save(matiere); // ← on save mais on n'utilise pas le retour

        // On recharge avec les enseignants pour le toDTO()
        Matiere updated = matiereRepository.findByIdWithEnseignants(id)
                .orElseThrow(() -> new EntityNotFoundException("Matière non trouvée avec l'id : " + id));

        return toDTO(updated); // ← on mappe l'entité rechargée proprement
    }

    // ─── DELETE ───────────────────────────────────────────────
    public void delete(Long id) {
        if (!matiereRepository.existsById(id)) {
            throw new EntityNotFoundException("Matière non trouvée avec l'id : " + id);
        }
        matiereRepository.deleteById(id);
    }

    // ─── MAPPER entité → DTO ──────────────────────────────────
    private MatiereDto toDTO(Matiere matiere) {
        MatiereDto dto = new MatiereDto();
        dto.setId(matiere.getId());
        dto.setNom(matiere.getNom());
        dto.setVolumeHeure(matiere.getVolumeHeure());

        // Les enseignants peuvent être null si pas encore attribués
        if (matiere.getEnseignants() != null) {
            List<EnseignantSummaryDto> enseignantDTOs = matiere.getEnseignants()
                    .stream()
                    .map(this::toEnseignantSummary)
                    .collect(Collectors.toList());
            dto.setEnseignants(enseignantDTOs);
        }

        return dto;
    }

    private EnseignantSummaryDto toEnseignantSummary(Enseignant enseignant) {
        EnseignantSummaryDto dto = new EnseignantSummaryDto();
        dto.setId(enseignant.getId());
        dto.setNom(enseignant.getNom());
        dto.setPrenom(enseignant.getPrenom());
        return dto;
    }
}