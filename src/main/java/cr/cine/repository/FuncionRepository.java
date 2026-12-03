package cr.cine.repository;
import cr.cine.domain.*; 
import java.util.*; 
import java.time.*; 
import org.springframework.data.jpa.repository.*; 
import org.springframework.data.repository.query.Param;
public interface FuncionRepository extends JpaRepository<Funcion,Long> {
    @Lock
        (jakarta.persistence.LockModeType.PESSIMISTIC_WRITE)
    @Query("select f from Funcion f where f.id=:id") 
        Optional<Funcion> bloquear(
                @Param("id") Long id);
@Query("select f from Funcion f where f.activa=true and f.pelicula.activa=true and f.fechaHora>:ahora and f.fechaHora between :desde and :hasta order by f.fechaHora") 
        List<Funcion> porFechas(LocalDateTime ahora, LocalDateTime desde, LocalDateTime hasta);
@Query("select f from Funcion f where f.activa=true and f.pelicula.activa=true and f.fechaHora>:ahora and lower(f.pelicula.genero)=lower(:genero)") 
        List<Funcion> porGenero(LocalDateTime ahora,String genero);
@Query("select f from Funcion f where f.activa=true and f.pelicula.activa=true and f.fechaHora>:ahora and lower(f.pelicula.titulo) like lower(concat('%',:titulo,'%'))") 
        List<Funcion> porTitulo(LocalDateTime ahora,String titulo);}