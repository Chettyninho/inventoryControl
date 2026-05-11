package elpelired.inventoryControl.Entities;

import jakarta.persistence.*;

@Entity
@Table(name="Box")
public class Box {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
//    private String qrCode;   Ya veremos si lo uso

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

//    getter & setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


//    constructor


    public Box() {
    }

    public Box(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

}

