package pe.chira.taskflow.controller;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import pe.chira.taskflow.exception.BadRequestException;
import pe.chira.taskflow.model.Tarea;
import pe.chira.taskflow.model.Usuario;
import pe.chira.taskflow.repository.UsuarioRepository;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private UsuarioRepository repository;

    public UsuarioController (UsuarioRepository repository){
        this.repository = repository;
    }

    @GetMapping("/paginar")
    Page<Usuario> paginar(@PageableDefault(size = 5, sort = "nombre", direction = Sort.Direction.ASC)
                          Pageable pageable){
        return repository.findAll(pageable);
    }

    @GetMapping
    List<Usuario> listar(){
        return repository.findAll();
    }

    @GetMapping("/{id}")
    Usuario obtener(@PathVariable Integer id){
        return  repository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    @GetMapping("/{idUsuario}/tareas")
    List<Tarea> listarTareasUsuario(@PathVariable Integer idUsuario){
        Usuario usuario = repository.findById(idUsuario).orElseThrow(EntityNotFoundException::new);

        return usuario.getTareas();
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    Usuario crear(@RequestBody @Validated Usuario usuario){
        boolean emailYaRegistrado = true;

        if (emailYaRegistrado){
            throw new BadRequestException("El email y fue registrado");
        }
        usuario.setFechaCreacion(LocalDateTime.now());
        return repository.save(usuario);
    }
    
    @PutMapping("/{id}")
    Usuario actualizar(@PathVariable Integer id, @RequestBody @Validated Usuario form){
        Usuario usuario = repository.findById(id).orElseThrow(EntityNotFoundException::new);

        usuario.setNombre(form.getNombre());
        usuario.setEmail(form.getEmail());
        usuario.setClave(form.getClave());
        usuario.setRol(form.getRol());

        return repository.save(usuario);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    void eliminar(@PathVariable Integer id){
        Usuario usuario = repository.findById(id).orElseThrow(EntityNotFoundException::new);
        repository.delete(usuario);
    }

    @GetMapping("/{idUsuarios}/tareas")
    List<Tarea> obtenerTarea(@PathVariable Integer idUsuarios){
        Usuario usuario = repository.findById(idUsuarios).orElseThrow(EntityNotFoundException::new);
        return usuario.getTareas();
    }
}
