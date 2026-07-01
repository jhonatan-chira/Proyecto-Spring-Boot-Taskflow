package pe.chira.taskflow.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@JsonPropertyOrder({
    "id",
    "nombre",
    "email",
    "clave",
    "rol",
    "fechaCreacion"
})
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String email;
    private String clave;

    @Enumerated(EnumType.STRING)
    private Rol rol;

    @Column(name = "fecha_crea")
    private LocalDateTime fechaCreacion;

    @JsonIgnore
    @OneToMany(mappedBy = "responsable", fetch = FetchType.LAZY)
    private List<Tarea> tareas;

    public enum Rol {
        ADMIN,
        NORMAL
    }
}
