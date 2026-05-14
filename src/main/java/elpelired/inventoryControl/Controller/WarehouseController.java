package elpelired.inventoryControl.Controller;

import elpelired.inventoryControl.Entities.Box;
import elpelired.inventoryControl.Entities.Location;
import elpelired.inventoryControl.Service.WarehouseServices;
import jakarta.validation.Valid;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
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
    public String warehouseContent(@PathVariable ("id_wh") int id_wh,
                                   Model model){
//        List<Box> boxList = warehouseServices.listBoxinWarehouses(id_wh);

//        model.addAttribute("boxInWarehouses", BoxsListInWarehouse);

        return "showWarehouse";
    }
}
