package ali.com.Schedule.Controllers;

import ali.com.Schedule.Dtos.CreneauDto;
import ali.com.Schedule.Services.CreneauxService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/creneaux")
@CrossOrigin(origins = "*") // À adapter selon ton frontend
public class CreneauxController {

    private final CreneauxService service;

    public CreneauxController(CreneauxService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<CreneauDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreneauDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<CreneauDto> create(@RequestBody CreneauDto dto) {
        CreneauDto created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CreneauDto> update(@PathVariable Long id, @RequestBody CreneauDto dto) {
        CreneauDto updated = service.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
