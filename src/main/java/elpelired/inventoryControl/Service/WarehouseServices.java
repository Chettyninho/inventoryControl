package elpelired.inventoryControl.Service;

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
        List<Location> WarehousesList = whRepository.findAll();

        for(Location l : WarehousesList){
            System.out.println("locacionee:" + l.toString());
        }
        return WarehousesList;
    }

    public Location saveWarehouse(Location location) {
        return whRepository.save(location);
    }
}
