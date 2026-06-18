package app.repos;

import app.models.SportInventory;
import org.springframework.data.repository.CrudRepository;

public interface SportInventoryRepository extends CrudRepository<SportInventory, Long> {
}