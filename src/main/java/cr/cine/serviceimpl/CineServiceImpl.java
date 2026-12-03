package cr.cine.serviceimpl;
import cr.cine.domain.*;
import cr.cine.repository.*; 
import cr.cine.service.*; 
import java.time.*; 
import java.util.*;
import org.springframework.stereotype.Service; 
import org.springframework.transaction.annotation.Transactional; 
import org.springframework.security.crypto.password.PasswordEncoder;
@Service 

public class CineServiceImpl implements CineService {
private final FuncionRepository funciones; 
private final ReservaRepository reservas; 
private final UsuarioRepository usuarios;
private final RolRepository roles;
private final PeliculaRepository peliculas;
private final PasswordEncoder encoder;

public CineServiceImpl(
        FuncionRepository f,
        ReservaRepository r,
        UsuarioRepository u,
        RolRepository ro,
        PeliculaRepository p,
        PasswordEncoder e){
    funciones=f;
    reservas=r;
    usuarios=u;
    roles=ro;
    peliculas=p;
    encoder=e;
}

private LocalDateTime ahora(){
    return LocalDateTime.now(ZoneId.of("America/Costa_Rica"));
}

public List<Funcion> cartelera(
        LocalDateTime desde,LocalDateTime hasta,String genero,String titulo){
    var hoy=ahora();
    var lista=funciones.porFechas(hoy,desde==null?hoy:desde,hasta==null?hoy.plusYears(100):hasta);
    if(genero!=null&&!genero.isBlank()){
        var ids=funciones.porGenero(hoy,genero).stream().map(Funcion::getId).toList();lista.removeIf(f->!ids.contains(f.getId()));
    }
    if(titulo!=null&&!titulo.isBlank()){
        var ids=funciones.porTitulo(hoy,titulo).stream().map(Funcion::getId).toList(); lista.removeIf(f->!ids.contains(f.getId()));
    }
            return lista;
}

@Transactional
        (isolation=org.springframework.transaction.annotation.Isolation.READ_COMMITTED) 
public void reservar(Long id,int cantidad,String email){
    var f=funciones.bloquear(id).orElseThrow(); 
    var u=usuarios.findByEmail(email).orElseThrow();
    if(!u.getActivo()||cantidad<=0||!f.getActiva()||!f.getPelicula().getActiva()||!f.getFechaHora().isAfter(ahora())||reservas.ocupadas(id)+cantidad>f.getCapacidad())
        throw new IllegalArgumentException("Función no disponible o cupo insuficiente"); 
    var r=new Reserva();
    r.setFuncion(f);
    r.setUsuario(u);
    r.setCantidad(cantidad);
    r.setEstado("CONFIRMADA");
    r.setFechaCreacion(ahora());
    reservas.save(r);
}

@Transactional(
        isolation=org.springframework.transaction.annotation.Isolation.READ_COMMITTED) 
public void cancelar(Long id,String email){
    var previa=reservas.findByIdAndUsuarioEmail(id,email).orElseThrow();
    var f=funciones.bloquear(previa.getFuncion().getId()).orElseThrow(); 
    if(!f.getFechaHora().isAfter(ahora()))
        throw new IllegalArgumentException("La función ya inició"); 
    previa.setEstado("CANCELADA");
    reservas.save(previa);
}

@Transactional
public void guardarUsuario(Usuario u,String rol,boolean publico){
    if(u.getNombre()==null||u.getNombre().isBlank()||u.getNombre().length()>150||u.getEmail()==null||!u.getEmail().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")||u.getEmail().length()>200)
        throw new IllegalArgumentException("Datos inválidos"); 
    if(publico){u.setId(null);
    u.setActivo(true);rol="USUARIO";
    }
    var existente=usuarios.findByEmail(u.getEmail());
    if(existente.isPresent()&&!Objects.equals(existente.get().getId(),u.getId()))
        throw new IllegalArgumentException("Correo registrado");
    if(u.getPassword()==null||u.getPassword().isBlank()){
        if(u.getId()==null)
            throw new IllegalArgumentException("Contraseña requerida");
        u.setPassword(usuarios.findById(u.getId()).orElseThrow().getPassword());
    }
    else
    {
        if(u.getPassword().length()<8||u.getPassword().length()>72)
            throw new IllegalArgumentException("Contraseña de 8 a 72 caracteres");
        u.setPassword(encoder.encode(u.getPassword()));
    }
    u.setRol(roles.findByNombre(rol).orElseThrow());
    usuarios.save(u);
}

public void guardarPelicula(Pelicula p){
    if(p.getTitulo()==null||p.getTitulo().isBlank()||p.getTitulo().length()>150||p.getGenero()==null||p.getGenero().isBlank()
            ||p.getGenero().length()>80||p.getSinopsis()==null
            ||p.getSinopsis().isBlank()
            ||p.getSinopsis().length()>1000
            ||p.getDuracionMin()==null||p.getDuracionMin()<1
            ||p.getDuracionMin()>65535)
        throw new IllegalArgumentException("Datos de película inválidos");peliculas.save(p);
}

@Transactional
        (isolation=org.springframework.transaction.annotation.Isolation.READ_COMMITTED) 
public void guardarFuncion(Funcion f){
    if(f.getId()!=null)funciones.bloquear(f.getId()).orElseThrow();
    if(f.getPelicula()==null||f.getSala()==null
            ||f.getSala().isBlank()
            ||f.getSala().length()>50
            ||f.getFechaHora()==null
            ||f.getPrecio()==null
            ||f.getPrecio().signum()<0
            ||f.getCapacidad()==null||f.getCapacidad()<1
            ||f.getCapacidad()>65535||(f.getId()!=null&&reservas.ocupadas(f.getId())>f.getCapacidad()))
        throw new IllegalArgumentException("Datos de función inválidos");funciones.save(f);
}

}