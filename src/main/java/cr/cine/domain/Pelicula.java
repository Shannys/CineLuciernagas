package cr.cine.domain;
import jakarta.persistence.*; 
import java.time.*; 
import java.math.*;
@Entity 
@Table
        (name="pelicula")
public class Pelicula {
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
        (length=150,nullable=false)
private String titulo;
public String getTitulo(){
    return titulo;
}
public void setTitulo(String valor){
    this.titulo=valor;
}

@Column
        (length=80,nullable=false) 
private String genero;
public String getGenero(){
    return genero;
}
public void setGenero(String valor){
    this.genero=valor;

}
@Column
        (name="duracion_min",columnDefinition="SMALLINT UNSIGNED",nullable=false) 
private Integer duracionMin;
public Integer getDuracionMin(){
    return duracionMin;
}
public void setDuracionMin(Integer valor){
    this.duracionMin=valor;
}

@Column
        (length=1000,nullable=false)
private String sinopsis;
public String getSinopsis(){
    return sinopsis;
}
public void setSinopsis(String valor){
    this.sinopsis=valor;
}

 private boolean activa=true;
public boolean getActiva(){return activa;}
public void setActiva(boolean valor){
    this.activa=valor;
}
}