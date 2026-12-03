package cr.cine.domain;
import jakarta.persistence.*; 
import java.time.*; 
import java.math.*;
@Entity 
@Table
        (name="rol") 
public class Rol {
@Id
@GeneratedValue
        (strategy=GenerationType.IDENTITY) 
private Long id;
public Long getId(){
    return id;
}
public void setId(Long id){
    this.id=id;
}
@Column
        (length=30,nullable=false,unique=true)
private String nombre;
public String getNombre(){
    return nombre;
}
public void setNombre(String valor){
    this.nombre=valor;
}
}