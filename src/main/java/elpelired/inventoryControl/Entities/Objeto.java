package elpelired.inventoryControl.Entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="Object")
public class Objeto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private String descripcion;
    private float stockTotal;

    @OneToMany(mappedBy = "objeto")
    private List<ObjectBox> cajas;

    //getter and setter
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

    public String getDescription() {
        return descripcion;
    }

    public void setDescription(String description) {
        this.descripcion = description;
    }

    public float getStockTotal() {
        return stockTotal;
    }

    public void setStockTotal(float stockTotal) {
        this.stockTotal = stockTotal;
    }

    //constructor

    public Objeto() {
    }

    public Objeto(int id, String nombre, String description, float stockTotal) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = description;
        this.stockTotal = stockTotal;
    }
}