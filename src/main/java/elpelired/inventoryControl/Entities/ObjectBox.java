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
}
