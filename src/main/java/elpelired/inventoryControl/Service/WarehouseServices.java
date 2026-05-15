package elpelired.inventoryControl.Service;

import elpelired.inventoryControl.DTO.CreateBoxRequest;
import elpelired.inventoryControl.Entities.Box;
import elpelired.inventoryControl.Entities.Location;
import elpelired.inventoryControl.Repository.BoxRepository;
import elpelired.inventoryControl.Repository.WarehousesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WarehouseServices {
    @Autowired
    WarehousesRepository whRepository;
    @Autowired
    BoxRepository boxRepository;

    public List<Location> listWarehosues(){

        return whRepository.findAll();
    }

    public Location saveWarehouse(Location location) {

        return whRepository.save(location);
    }

    public List<Box> listBoxinWarehouses(int id_warehouse) {
        return boxRepository.findByLocationId(id_warehouse);
    }

    public Box createBox(CreateBoxRequest boxRequest){
        Optional<Location> locationExist = whRepository.findById(Long.valueOf(boxRequest.getLocationId()));
        if(locationExist.isPresent()){
            Location location = locationExist.get();
            Box box = new Box(boxRequest.getNombreCaja(), location);
            return boxRepository.save(box);
        }else{
            return null;
        }
    }
}
