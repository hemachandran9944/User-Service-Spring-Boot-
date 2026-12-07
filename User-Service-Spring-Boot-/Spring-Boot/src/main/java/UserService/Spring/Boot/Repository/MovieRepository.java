package UserService.Spring.Boot.Repository;

import UserService.Spring.Boot.Modules.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<MovieEntity, Long>{
}
