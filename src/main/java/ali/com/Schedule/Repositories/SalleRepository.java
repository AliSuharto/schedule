package ali.com.Schedule.Repositories;

import ali.com.Schedule.Models.Salles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalleRepository extends JpaRepository<Salles, Long> {



}
