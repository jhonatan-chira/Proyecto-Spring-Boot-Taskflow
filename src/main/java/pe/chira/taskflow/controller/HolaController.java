package pe.chira.taskflow.controller;

import org.springframework.web.bind.annotation.*;
import pe.chira.taskflow.model.Tarea;
import pe.chira.taskflow.model.Usuario;

@RestController
public class HolaController {

    @RequestMapping(value = "saludar", method = RequestMethod.GET)
    String saludar(@RequestParam(required = false) String nombres,
                   @RequestParam(required = false) String apellidos){
        if (nombres==null && apellidos==null){
            return "Hola mundo";
        } else if (nombres !=null && apellidos==null) {
            return "Hola " + nombres + "!";
        } else {
            return "Hola " + nombres + " " + apellidos + "!";
        }
    }

    @RequestMapping(value = "tareas/crear", method = RequestMethod.POST)
    Tarea crearTarea(@RequestBody Tarea tarea){
        return tarea;
    }

    @RequestMapping(value = "usuarios/crear", method = RequestMethod.POST)
    Usuario crearUsuario (@RequestBody Usuario usuario){
        return usuario;
    }
}
