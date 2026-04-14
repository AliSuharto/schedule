package ali.com.Schedule.Controllers;

import ali.com.Schedule.Dtos.MatiereDto;
import ali.com.Schedule.Dtos.Request.MatiereRequestDto;
import ali.com.Schedule.Services.MatiereService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/matieres")
@RequiredArgsConstructor
public class MatiereController {

    private final MatiereService matiereService;

    // POST /api/matieres
    @PostMapping
    public ResponseEntity<MatiereDto> create(@RequestBody MatiereRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(matiereService.create(dto));
    }

    // GET /api/matieres
    @GetMapping
    public ResponseEntity<List<MatiereDto>> getAll() {
        return ResponseEntity.ok(matiereService.getAll());
    }

    // GET /api/matieres/{id}
    @GetMapping("/{id}")
    public ResponseEntity<MatiereDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(matiereService.getById(id));
    }

    // PUT /api/matieres/{id}
    @PutMapping("/{id}")
    public ResponseEntity<MatiereDto> update(@PathVariable Long id, @RequestBody MatiereRequestDto dto) {
        return ResponseEntity.ok(matiereService.update(id, dto));
    }

    // DELETE /api/matieres/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        matiereService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
