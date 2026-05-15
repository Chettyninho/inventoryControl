package elpelired.inventoryControl.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CreateBoxRequest {

    @NotBlank
    @Pattern( regexp = "^[\\p{L}0-9\\s-]{3,100}$", message = "Nombre inválido" )
    private String nombreCaja;

    private int locationId;

    public String getNombreCaja() {
        return nombreCaja;
    }

    public void setNombreCaja(String nombreCaja) {
        this.nombreCaja = nombreCaja;
    }

    public int getLocationId() {
        return locationId;
    }

    public void setLocationId(int locationId) {
        this.locationId = locationId;
    }
}