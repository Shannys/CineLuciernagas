package cr.cine.domain;
import jakarta.persistence.*; 
import java.time.*; 
import java.math.*;
@Entity
@Table
        (name="reserva")
public class Reserva {
@Id 
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
public Long getId(){
    return id;
}
public void setId(Long id){
    this.id=id;
}
@ManyToOne
        (optional=false) @JoinColumn(name="usuario_id") 
private Usuario usuario;
public Usuario getUsuario(){
    return usuario;
}
public void setUsuario(Usuario valor){
    this.usuario=valor;
}

@ManyToOne
        (optional=false) @JoinColumn(name="funcion_id")
private Funcion funcion;
public Funcion getFuncion(){
    return funcion;
}
public void setFuncion(Funcion valor){
    this.funcion=valor;
}

@Column
        (columnDefinition="SMALLINT UNSIGNED",nullable=false) 
private Integer cantidad;
public Integer getCantidad(){
    return cantidad;
}
public void setCantidad(Integer valor){
    this.cantidad=valor;
}
@Column
        (length=12,nullable=false) 
private String estado;
public String getEstado(){
    return estado;
}
public void setEstado(String valor){
    this.estado=valor;
}
@Column
        (name="fecha_creacion",columnDefinition="TIMESTAMP",nullable=false) 
private LocalDateTime fechaCreacion;
public LocalDateTime getFechaCreacion(){
    return fechaCreacion;
} 
public void setFechaCreacion(LocalDateTime valor){
    this.fechaCreacion=valor;
}
}