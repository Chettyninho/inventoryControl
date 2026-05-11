package elpelired.inventoryControl.Entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="Location")
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombreAlmacen;
    private String ciudad;
    private String pais;

    @OneToMany(mappedBy = "location")
    List<Box> cajas;

}
