package ali.com.Schedule.Services;


import ali.com.Schedule.Dtos.AnneeScolaireDto;

import ali.com.Schedule.Dtos.Request.AnneeScolaireRequestDto;
import ali.com.Schedule.Models.AnneeScolaire;
import ali.com.Schedule.Repositories.AnneeScolaireRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnneeScolaireService {

    private final AnneeScolaireRepository anneeRepository;

    // ─── CREATE ───────────────────────────────────────────────
    public AnneeScolaireDto create(AnneeScolaireRequestDto dto) {
        validerAnnees(dto.getAnneeDebut(), dto.getAnneeFin());

        // Unicité : combinaison anneeDebut + anneeFin
        if (anneeRepository.existsByAnneeDebutAndAnneeFin(dto.getAnneeDebut(), dto.getAnneeFin())) {
            throw new IllegalArgumentException(
                    "L'année scolaire '" + libelle(dto.getAnneeDebut(), dto.getAnneeFin()) + "' existe déjà."
            );
        }

        AnneeScolaire annee = new AnneeScolaire();
        annee.setAnneeDebut(dto.getAnneeDebut());
        annee.setAnneeFin(dto.getAnneeFin());

        anneeRepository.save(annee);

        return toDto(annee);
    }

    // ─── GET ALL ──────────────────────────────────────────────
    public List<AnneeScolaireDto> getAll() {
        return anneeRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // ─── GET BY ID ────────────────────────────────────────────
    public AnneeScolaireDto getById(Long id) {
        AnneeScolaire annee = anneeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Année scolaire non trouvée avec l'id : " + id));
        return toDto(annee);
    }

    // ─── UPDATE ───────────────────────────────────────────────
    public AnneeScolaireDto update(Long id, AnneeScolaireRequestDto dto) {
        AnneeScolaire annee = anneeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Année scolaire non trouvée avec l'id : " + id));

        validerAnnees(dto.getAnneeDebut(), dto.getAnneeFin());

        // Unicité sauf elle-même
        if (anneeRepository.existsByAnneeDebutAndAnneeFinAndIdNot(dto.getAnneeDebut(), dto.getAnneeFin(), id)) {
            throw new IllegalArgumentException(
                    "L'année scolaire '" + libelle(dto.getAnneeDebut(), dto.getAnneeFin()) + "' existe déjà."
            );
        }

        annee.setAnneeDebut(dto.getAnneeDebut());
        annee.setAnneeFin(dto.getAnneeFin());

        anneeRepository.save(annee);

        return toDto(annee);
    }

    // ─── DELETE ───────────────────────────────────────────────
    public void delete(Long id) {
        if (!anneeRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Année scolaire non trouvée avec l'id : " + id);
        }
        anneeRepository.deleteById(id);
    }

    // ─── VALIDATION ───────────────────────────────────────────
    private void validerAnnees(Year anneeDebut, Year anneeFin) {
        if (anneeDebut == null || anneeFin == null) {
            throw new IllegalArgumentException(
                    "L'année de début et l'année de fin sont obligatoires."
            );
        }
        if (!anneeFin.isAfter(anneeDebut)) {
            throw new IllegalArgumentException(
                    "L'année de fin doit être après l'année de début."
            );
        }
        if (anneeFin.getValue() - anneeDebut.getValue() != 1) {
            throw new IllegalArgumentException(
                    "L'année scolaire doit durer exactement 1 an. Ex: 2024/2025."
            );
        }
    }

    // ─── MAPPER entité → DTO ──────────────────────────────────
    private AnneeScolaireDto toDto(AnneeScolaire annee) {
        AnneeScolaireDto dto = new AnneeScolaireDto();
        dto.setId(annee.getId());
        dto.setAnneeDebut(annee.getAnneeDebut());
        dto.setAnneeFin(annee.getAnneeFin());
        dto.setLibelle(libelle(annee.getAnneeDebut(), annee.getAnneeFin()));
        return dto;
    }

    // ─── LIBELLE ──────────────────────────────────────────────
    private String libelle(Year debut, Year fin) {
        return debut.getValue() + "/" + fin.getValue(); // ex: "2024/2025"
    }
}
