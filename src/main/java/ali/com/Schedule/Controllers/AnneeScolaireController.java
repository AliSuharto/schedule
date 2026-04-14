package ali.com.Schedule.Controllers;

import ali.com.Schedule.Dtos.AnneeScolaireDto;
import ali.com.Schedule.Dtos.Request.AnneeScolaireRequestDto;
import ali.com.Schedule.Services.AnneeScolaireService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/annees")
@RequiredArgsConstructor
public class AnneeScolaireController {

    private final AnneeScolaireService anneeService;

    // POST /api/annees
    @PostMapping
    public ResponseEntity<AnneeScolaireDto> create(@RequestBody AnneeScolaireRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(anneeService.create(dto));
    }

    // GET /api/annees
    @GetMapping
    public ResponseEntity<List<AnneeScolaireDto>> getAll() {
        return ResponseEntity.ok(anneeService.getAll());
    }

    // GET /api/annees/{id}
    @GetMapping("/{id}")
    public ResponseEntity<AnneeScolaireDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(anneeService.getById(id));
    }

    // PUT /api/annees/{id}
    @PutMapping("/{id}")
    public ResponseEntity<AnneeScolaireDto> update(
            @PathVariable Long id,
            @RequestBody AnneeScolaireRequestDto dto) {
        return ResponseEntity.ok(anneeService.update(id, dto));
    }

    // DELETE /api/annees/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        anneeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}