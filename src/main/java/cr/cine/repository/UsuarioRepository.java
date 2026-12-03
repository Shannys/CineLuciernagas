package cr.cine.repository;
import cr.cine.domain.*; 
import java.util.*; 
import java.time.*; 
import org.springframework.data.jpa.repository.*; 
import org.springframework.data.repository.query.Param;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
    Optional<Usuario> findByEmail(String email);
}