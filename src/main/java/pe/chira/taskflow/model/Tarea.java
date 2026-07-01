package pe.chira.taskflow.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@JsonPropertyOrder({
        "id",
        "titulo",
        "descripcion",
        "estado",
        "prioridad",
        "fechaCreacion",
        "fechaLimite"
})
public class Tarea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String titulo;
    private String descripcion;

    @Enumerated(EnumType.STRING)
    private Estado estado;

    private Integer prioridad;

    @Column(name = "fecha_crea")
    private LocalDateTime fechaCreacion;

    private LocalDate fechaLimite;

    @ManyToOne
    @JoinColumn(name = "responsable_id", referencedColumnName = "id")
    private Usuario responsable;

    public enum Estado {
        CREADO, //0
        ASIGNADO, //1
        FINALIZADO //2
    }
}
