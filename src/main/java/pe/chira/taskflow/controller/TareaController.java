package pe.chira.taskflow.controller;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pe.chira.taskflow.model.Tarea;
import pe.chira.taskflow.model.Usuario;
import pe.chira.taskflow.repository.TareaRepository;
import pe.chira.taskflow.repository.UsuarioRepository;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/tareas")
@AllArgsConstructor
public class TareaController {

    private final TareaRepository tareaRepository;

    private final UsuarioRepository usuarioRepository;

    @GetMapping("/paginar")
    Page<Tarea> paginar(@PageableDefault(size = 5) Pageable pageable){
        return tareaRepository.findAll(pageable);
    }

    @GetMapping
    List<Tarea> listar(){
        return tareaRepository.findAll();
    }

    @GetMapping("/{id}")
    Tarea obtener(@PathVariable Integer id){
        return tareaRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    Tarea crear(@RequestBody Tarea tarea){
        tarea.setFechaCreacion(LocalDateTime.now());
        tarea.setEstado(Tarea.Estado.CREADO);

        return tareaRepository.save(tarea);
    }

    @PutMapping("/{id}")
    Tarea actualizar(@PathVariable Integer id, @RequestBody Tarea form){
        Tarea tarea = tareaRepository.findById(id).orElseThrow(EntityNotFoundException::new);

        tarea.setTitulo(form.getTitulo());
        tarea.setDescripcion(form.getDescripcion());
        tarea.setPrioridad(form.getPrioridad());
        tarea.setFechaLimite(form.getFechaLimite());
        return tareaRepository.save(tarea);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    void eliminar(@PathVariable Integer id){
        Tarea tarea = tareaRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        tareaRepository.delete(tarea);
    }

    @PutMapping("/{idTarea}/asignar-responsable/{idUsuario}")
    Tarea asignarResponsable(@PathVariable Integer idTarea, @PathVariable Integer idUsuario){
        Tarea tarea = tareaRepository.findById(idTarea).orElseThrow(EntityNotFoundException::new);
        Usuario usuario = usuarioRepository.findById(idUsuario).orElseThrow(EntityNotFoundException::new);

        tarea.setResponsable(usuario);
        tarea.setEstado(Tarea.Estado.ASIGNADO);

        return tareaRepository.save(tarea);
    }

}
