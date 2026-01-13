package ali.com.Schedule.Repositories;

import ali.com.Schedule.Models.Classes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClasseRepository extends JpaRepository<Classes, Long> {


}
