package ali.com.Schedule.Controllers;


import ali.com.Schedule.Dtos.EnseignantDto;
import ali.com.Schedule.Dtos.Request.EnseignantRequestDto;
import ali.com.Schedule.Services.EnseignantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/enseignants")
@RequiredArgsConstructor
public class EnseignantController {

    private final EnseignantService enseignantService;

    // POST /api/enseignants
    @PostMapping
    public ResponseEntity<EnseignantDto> create(@RequestBody EnseignantRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enseignantService.create(dto));
    }

    // GET /api/enseignants
    @GetMapping
    public ResponseEntity<List<EnseignantDto>> getAll() {
        return ResponseEntity.ok(enseignantService.getAll());
    }

    // GET /api/enseignants/{id}
    @GetMapping("/{id}")
    public ResponseEntity<EnseignantDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(enseignantService.getById(id));
    }

    // PUT /api/enseignants/{id}
    @PutMapping("/{id}")
    public ResponseEntity<EnseignantDto> update(@PathVariable Long id, @RequestBody EnseignantRequestDto dto) {
        return ResponseEntity.ok(enseignantService.update(id, dto));
    }

    // DELETE /api/enseignants/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        enseignantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
