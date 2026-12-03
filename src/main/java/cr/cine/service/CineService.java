package cr.cine.service;
import cr.cine.domain.*; 
import java.util.*; 
import java.time.*;

public interface CineService {
    List<Funcion> cartelera(LocalDateTime desde,LocalDateTime hasta,String genero,String titulo);
    void reservar(Long id,int cantidad,String email);
    void cancelar(Long id,String email);
    void guardarUsuario(Usuario u,String rol,boolean publico);
    void guardarPelicula(Pelicula p);
    void guardarFuncion(Funcion f); 
}