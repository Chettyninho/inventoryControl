package elpelired.inventoryControl.Controller;

import elpelired.inventoryControl.Entities.Location;
import elpelired.inventoryControl.Service.WarehouseServices;
import jakarta.validation.Valid;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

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
}
