package pe.chira.taskflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.chira.taskflow.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
