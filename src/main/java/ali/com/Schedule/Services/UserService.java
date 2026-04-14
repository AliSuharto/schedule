package ali.com.Schedule.Services;

import ali.com.Schedule.Dtos.UserDto;
import ali.com.Schedule.Dtos.Response.UserResponseDto;
import ali.com.Schedule.Models.RoleType;
import ali.com.Schedule.Models.Users;
import ali.com.Schedule.Repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // ── Créer un utilisateur ──────────────────────────────────────────
    public UserResponseDto createUser(UserDto dto) {
        if (userRepository.existsByMail(dto.getMail())) {
            throw new RuntimeException("Un utilisateur avec cet email existe déjà.");
        }
        if (userRepository.existsByPseudo(dto.getPseudo())) {
            throw new RuntimeException("Ce pseudo est déjà pris.");
        }

        Users user = toEntity(dto);
        Users saved = userRepository.save(user);
        return toResponseDto(saved);
    }

    // ── Tous les utilisateurs (retour filtré) ─────────────────────────
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    // ── Par nom ───────────────────────────────────────────────────────
    public List<UserResponseDto> getUsersByNom(String nom) {
        return userRepository.findByNomIgnoreCase(nom)
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    // ── Par mail ──────────────────────────────────────────────────────
    public UserResponseDto getUserByMail(String mail) {
        Users user = userRepository.findByMail(mail)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec le mail : " + mail));
        return toResponseDto(user);
    }

    // ── Par rôle ──────────────────────────────────────────────────────
    public List<UserResponseDto> getUsersByRole(RoleType role) {
        return userRepository.findByRole(role)
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    // ── Mappers ───────────────────────────────────────────────────────
    private Users toEntity(UserDto dto) {
        Users user = new Users();
        user.setNom(dto.getNom());
        user.setPrenom(dto.getPrenom());
        user.setPseudo(dto.getPseudo());
        user.setMail(dto.getMail());
        user.setRole(dto.getRole());
        return user;
    }

    private UserResponseDto toResponseDto(Users user) {
        return new UserResponseDto(
                user.getId(),
                user.getNom(),
                user.getPrenom(),
                user.getPseudo(),
                user.getRole()
                // Le mail n'est PAS inclus dans la réponse
        );
    }
}
