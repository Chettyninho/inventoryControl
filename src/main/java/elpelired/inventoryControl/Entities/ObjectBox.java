package elpelired.inventoryControl.Entities;

import jakarta.persistence.*;

import java.lang.Object;
import java.time.LocalDate;

@Entity
public class ObjectBox {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Objeto object;

    @ManyToOne
    @JoinColumn(name = "rol_id")
    private Box box;

    private LocalDate fechaCreacion;

    //Getter && Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Objeto getObject() {
        return object;
    }

    public void setObject(Objeto object) {
        this.object = object;
    }

    public Box getBox() {
        return box;
    }

    public void setBox(Box box) {
        this.box = box;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
