package ali.com.Schedule.Services;

import ali.com.Schedule.Dtos.CreneauDto;
import ali.com.Schedule.Dtos.Mapper.CreneauMapper;
import ali.com.Schedule.Repositories.CreneauxRepository;
import org.springframework.stereotype.Service;

import ali.com.Schedule.Models.Creneaux;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CreneauxService {

    private final CreneauxRepository repository;
    private final CreneauMapper mapper;

    public CreneauxService(CreneauxRepository repository, CreneauMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // === CREATE ===
    @Transactional
    public CreneauDto create(CreneauDto dto) {
        LocalTime debut = dto.getHeureDebut();
        LocalTime fin = dto.getHeureFin();

        if (debut == null || fin == null || !fin.isAfter(debut)) {
            throw new IllegalArgumentException("L'heure de fin doit être après l'heure de début");
        }

        // Vérifier si le créneau exact existe déjà
        if (repository.existsByHeureDebutAndHeureFin(debut, fin)) {
            throw new IllegalArgumentException("Ce créneau (" +
                    formatHeure(debut) + "-" + formatHeure(fin) + ") existe déjà");
        }

        Creneaux creneaux = mapper.toEntity(dto);
        Creneaux saved = repository.save(creneaux);
        return mapper.toDto(saved);
    }

    // === READ ALL (trié par heureDebut) ===
    public List<CreneauDto> getAll() {
        return repository.findAll().stream()
                .sorted((c1, c2) -> c1.getHeureDebut().compareTo(c2.getHeureDebut()))
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    // === READ BY ID ===
    public CreneauDto getById(Long id) {
        Creneaux creneaux = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Créneau non trouvé avec l'id : " + id));
        return mapper.toDto(creneaux);
    }

    // === UPDATE ===
    @Transactional
    public CreneauDto update(Long id, CreneauDto dto) {
        Creneaux existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Créneau non trouvé"));

        LocalTime newDebut = dto.getHeureDebut();
        LocalTime newFin = dto.getHeureFin();

        // Vérifier si le nouveau créneau existe déjà (sauf si c'est le même créneau)
        if (repository.existsByHeureDebutAndHeureFin(newDebut, newFin) &&
                !existing.getHeureDebut().equals(newDebut) ||
                !existing.getHeureFin().equals(newFin)) {
            throw new IllegalArgumentException("Ce créneau existe déjà");
        }

        existing.setHeureDebut(newDebut);
        existing.setHeureFin(newFin);

        Creneaux updated = repository.save(existing);
        return mapper.toDto(updated);
    }

    // === DELETE ===
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Créneau non trouvé avec l'id : " + id);
        }
        repository.deleteById(id);
    }

    private String formatHeure(LocalTime time) {
        int h = time.getHour();
        int m = time.getMinute();
        return m == 0 ? h + "h" : h + "h" + m;
    }
}
