package elpelired.inventoryControl.Service;

import elpelired.inventoryControl.Entities.Box;
import elpelired.inventoryControl.Entities.Location;
import elpelired.inventoryControl.Repository.WarehousesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WarehouseServices {
    @Autowired
    WarehousesRepository whRepository;

    public List<Location> listWarehosues(){

        return whRepository.findAll();
    }

    public Location saveWarehouse(Location location) {

        return whRepository.save(location);
    }

    public List<Box> listBoxinWarehouses(int id_warehouse) {
        return whRepository.findAllById(id_warehouse);
    }
}
