package elpelired.inventoryControl.Repository;

import elpelired.inventoryControl.Entities.Box;
import elpelired.inventoryControl.Entities.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WarehousesRepository extends JpaRepository<Location, Long> {

    public default List<Box> findAllByID_Warehouse(int id_Warehouse){
        //consulta para buscar id? no s necesario con jap yo cre....

        List<Box> boxList = null;
        return boxList;
    }
    //no se yo si esta est aok?
    List<Box> findAllById(int id);
}
