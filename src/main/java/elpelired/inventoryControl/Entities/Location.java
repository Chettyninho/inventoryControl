package elpelired.inventoryControl.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import java.util.List;

@Entity
@Table(name="Location")
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Pattern( regexp = "^[\\p{L}0-9\\s-]{3,100}$", message = "Nombre inválido")
    private String nombreAlmacen;
    @Pattern( regexp = "^[\\p{L}0-9\\s-]{3,50}$", message = "Ciudad inválida")
    private String ciudad;
    @Pattern( regexp = "^[\\p{L}0-9\\s-]{3,50}$", message = "País inválido")
    private String pais;

    @OneToMany(mappedBy = "location")
    @JsonIgnore
    List<Box> cajas;


    //getters && setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreAlmacen() {
        return nombreAlmacen;
    }

    public void setNombreAlmacen(String nombreAlmacen) {
        this.nombreAlmacen = nombreAlmacen;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public List<Box> getCajas() {
        return cajas;
    }

    public void setCajas(List<Box> cajas) {
        this.cajas = cajas;
    }

    @Override
    public String toString(){
        return "Nombre Almacen: " + this.nombreAlmacen + ". Ciudad: " + this.ciudad + ". País: " + this.pais;
    }

}
