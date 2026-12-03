package cr.cine.domain;
import jakarta.persistence.*; 
import java.time.*;
import java.math.*;
@Entity
@Table
        (name="usuario") 

public class Usuario {
@Id 
@GeneratedValue(strategy=GenerationType.IDENTITY) 
private Long id;
public Long getId(){
    return id;
}
public void setId(Long id){
    this.id=id;
}
@Column
        (length=150,nullable=false)
private String nombre;
public String getNombre(){
    return nombre;
} 
public void setNombre(String valor){
    this.nombre=valor;
}

@Column
        (length=200,nullable=false,unique=true)
private String email;
public String getEmail(){
    return email;
}
public void setEmail(String valor){
    this.email=valor;
}

@Column      
        (nullable=false) 
private String password;
public String getPassword(){
    return password;
}
public void setPassword(String valor){
    this.password=valor;
}
 private boolean activo=true;
public boolean getActivo(){
    return activo;
}
public void setActivo(boolean valor){
    this.activo=valor;
}

@ManyToOne
        (optional=false) @JoinColumn(name="rol_id")
private Rol rol;
public Rol getRol(){
    return rol;
}
public void setRol(Rol valor){
    this.rol=valor;
}
}