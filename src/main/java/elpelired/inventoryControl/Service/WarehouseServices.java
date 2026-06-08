package elpelired.inventoryControl.Service;

import elpelired.inventoryControl.DTO.CreateBoxRequest;
import elpelired.inventoryControl.Entities.Box;
import elpelired.inventoryControl.Entities.Location;
import elpelired.inventoryControl.Repository.BoxRepository;
import elpelired.inventoryControl.Repository.WarehousesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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
        Optional<Location> location = whRepository.findById((long) id_warehouse);
        List<Box> listBoxByLocation = boxRepository.findByLocationId(id_warehouse);
        if(location.isPresent() && !listBoxByLocation.isEmpty()){
            for (Box b : listBoxByLocation){
                if(b.getCantidadTotal() == null){
                    b.setCantidadTotal(0);
                }
            }
            return listBoxByLocation;
        }else{
            return new ArrayList<>();
        }
    }

    public Box createBox(CreateBoxRequest boxRequest){
        Optional<Location> locationExist = whRepository.findById(Long.valueOf(boxRequest.getLocationId()));
        if(locationExist.isPresent()){
            Location location = locationExist.get();
            Box box = new Box(boxRequest.getNombreCaja(), location);
            box.setCantidadTotal(0);
            return boxRepository.save(box);
        }else{
            return null;
        }
    }

    public Optional<Location> findWhByID(int id_wh) {
        return whRepository.findById((long)id_wh);
    }
}
