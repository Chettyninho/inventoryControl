package elpelired.inventoryControl.Repository;

import elpelired.inventoryControl.Entities.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WarehousesRepository extends JpaRepository<Location, Long> {

}
