package elpelired.inventoryControl.Controller;

import elpelired.inventoryControl.Service.BoxServices;
import org.springframework.stereotype.Controller;

@Controller
public class BoxController {

    private final BoxServices boxservices;

    public BoxController(BoxServices boxservices) {
        this.boxservices = boxservices;
    }

}
