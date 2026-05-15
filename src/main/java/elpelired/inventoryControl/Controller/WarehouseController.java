package elpelired.inventoryControl.Controller;

import elpelired.inventoryControl.DTO.CreateBoxRequest;
import elpelired.inventoryControl.Entities.Box;
import elpelired.inventoryControl.Entities.Location;
import elpelired.inventoryControl.Service.WarehouseServices;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class WarehouseController {

    private final WarehouseServices warehouseServices;

    public WarehouseController(WarehouseServices warehouseServices) {
        this.warehouseServices = warehouseServices;
    }

    @GetMapping("/warehouses")
    public String home(Model model){
        List<Location> warehousesList = warehouseServices.listWarehosues();

        model.addAttribute("warehouses", warehousesList);

        return "mainPage";
    }

    @PostMapping("/warehouses/api")
    @ResponseBody
    public Location create(@Valid @RequestBody Location location){
        return warehouseServices.saveWarehouse(location);
    }

    @GetMapping("/warehouse/contain/{id_wh}")
    public String warehouseContent(@PathVariable ("id_wh") int id_wh,  Model model){
        List<Box> boxList = warehouseServices.listBoxinWarehouses(id_wh);
        Location locationActual= boxList.get(0).getLocation();
        model.addAttribute("warehouse", locationActual);
        model.addAttribute("boxInWarehouses", boxList);
        return "showWarehouse";
    }

    @PostMapping("/warehouses/box/api")
    @ResponseBody
    public Box createBox(@Valid @RequestBody CreateBoxRequest boxRequest){
        return warehouseServices.createBox(boxRequest);
    }

}