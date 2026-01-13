package ali.com.Schedule.Repositories;

import ali.com.Schedule.Models.Matieres;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatiereRepository extends JpaRepository<Matieres,Long> {


}
