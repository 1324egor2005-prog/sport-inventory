package app.repos;

import app.models.Ball;
import org.springframework.data.repository.CrudRepository;

public interface BallRepository extends CrudRepository<Ball, Long> {
}