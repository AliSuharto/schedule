package ali.com.Schedule.Repositories;

import ali.com.Schedule.Models.Jours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JourRepository extends JpaRepository<Jours, Long> {


}
