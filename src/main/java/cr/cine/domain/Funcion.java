package cr.cine.domain;
import jakarta.persistence.*; 
import java.time.*;
import java.math.*;
@Entity 
@Table
        (name="funcion") 

public class Funcion {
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
        (optional=false) 
@JoinColumn(name="pelicula_id") 
private Pelicula pelicula;
public Pelicula getPelicula(){
    return pelicula;
}
public void setPelicula(Pelicula valor){
    this.pelicula=valor;
}
@Column
        (length=50,nullable=false) 
private String sala;
public String getSala(){
    return sala;
}
public void setSala(String valor){
    this.sala=valor;
}
@Column
        (name="fecha_hora",columnDefinition="DATETIME",nullable=false) 
@org.springframework.format.annotation.DateTimeFormat
        (iso=org.springframework.format.annotation.DateTimeFormat.ISO.DATE_TIME) 
private LocalDateTime fechaHora;
public LocalDateTime getFechaHora(){
    return fechaHora;
}
public void setFechaHora(LocalDateTime valor){
    this.fechaHora=valor;
}

@Column
        (precision=10,scale=2,nullable=false) 
private BigDecimal precio;
public BigDecimal getPrecio(){
    return precio;
}
public void setPrecio(BigDecimal valor){
    this.precio=valor;
}
@Column
        (columnDefinition="SMALLINT UNSIGNED",nullable=false) private Integer capacidad;

public Integer getCapacidad(){
    return capacidad;
}
public void setCapacidad(Integer valor){
    this.capacidad=valor;
}
 private boolean activa=true;
 
public boolean getActiva(){return activa;} public void setActiva(boolean valor){this.activa=valor;}
}