package ali.com.Schedule.Repositories;

import ali.com.Schedule.Models.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users, Long> {


}
