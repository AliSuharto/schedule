package ali.com.Schedule.Controllers;



import ali.com.Schedule.Dtos.UserDto;
import ali.com.Schedule.Dtos.Response.UserResponseDto;
import ali.com.Schedule.Models.RoleType;
import ali.com.Schedule.Services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // POST /api/users → Créer un utilisateur
    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserDto dto) {
        UserResponseDto created = userService.createUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // GET /api/users → Tous les utilisateurs (id, nom, prenom, pseudo, role)
    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // GET /api/users/nom/{nom} → Par nom
    @GetMapping("/nom/{nom}")
    public ResponseEntity<List<UserResponseDto>> getUsersByNom(@PathVariable String nom) {
        return ResponseEntity.ok(userService.getUsersByNom(nom));
    }

    // GET /api/users/mail/{mail} → Par mail
    @GetMapping("/mail/{mail}")
    public ResponseEntity<UserResponseDto> getUserByMail(@PathVariable String mail) {
        return ResponseEntity.ok(userService.getUserByMail(mail));
    }

    // GET /api/users/role/{role} → Par rôle (ex: /role/ADMIN)
    @GetMapping("/role/{role}")
    public ResponseEntity<List<UserResponseDto>> getUsersByRole(@PathVariable RoleType role) {
        return ResponseEntity.ok(userService.getUsersByRole(role));
    }
}
