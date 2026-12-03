package cr.cine.repository;
import cr.cine.domain.*; 
import java.util.*;
import java.time.*; 
import org.springframework.data.jpa.repository.*; 
import org.springframework.data.repository.query.Param;

public interface ReservaRepository extends JpaRepository<Reserva,Long> {
    List<Reserva> findByUsuarioEmailOrderByFechaCreacionDesc(String email); 
    Optional<Reserva> findByIdAndUsuarioEmail(Long id,String email); 
    @Query
        ("select coalesce(sum(r.cantidad),0) from Reserva r where r.funcion.id=:id and r.estado='CONFIRMADA'") long ocupadas(Long id);
}