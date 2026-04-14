package ali.com.Schedule.Controllers;


import ali.com.Schedule.Dtos.PeriodeAcademiqueDto;
import ali.com.Schedule.Dtos.Request.PeriodeAcademiqueRequestDto;
import ali.com.Schedule.Services.PeriodeAcademiqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/periodes")
@RequiredArgsConstructor
public class PeriodeAcademiqueController {

    private final PeriodeAcademiqueService periodeService;

    // POST /api/periodes
    @PostMapping
    public ResponseEntity<PeriodeAcademiqueDto> create(@RequestBody PeriodeAcademiqueRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(periodeService.create(dto));
    }

    // GET /api/periodes
    @GetMapping
    public ResponseEntity<List<PeriodeAcademiqueDto>> getAll() {
        return ResponseEntity.ok(periodeService.getAll());
    }

    // GET /api/periodes/{id}
    @GetMapping("/{id}")
    public ResponseEntity<PeriodeAcademiqueDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(periodeService.getById(id));
    }

    // PUT /api/periodes/{id}
    @PutMapping("/{id}")
    public ResponseEntity<PeriodeAcademiqueDto> update(
            @PathVariable Long id,
            @RequestBody PeriodeAcademiqueRequestDto dto) {
        return ResponseEntity.ok(periodeService.update(id, dto));
    }

    // DELETE /api/periodes/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        periodeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
