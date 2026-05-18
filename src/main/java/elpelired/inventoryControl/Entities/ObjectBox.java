package elpelired.inventoryControl.Entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class ObjectBox {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "objeto_id")
    private Objeto objeto;

    @ManyToOne
    @JoinColumn(name = "box_id")
    private Box box;

    private Integer cantidad;

    private LocalDate fechaEntrada;

    //Getter && Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Objeto getObjeto() {
        return objeto;
    }

    public void setObjeto(Objeto objeto) {
        this.objeto = objeto;
    }

    public Box getBox() {
        return box;
    }

    public void setBox(Box box) {
        this.box = box;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }
}
