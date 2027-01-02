package io.github.isrra29.backend.entity;
//File imports
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//Entity declaration
@Entity
@Table(name="estado_efecto")
public class EstadoEfecto {
    @Id
    @Column(name="id_status", length=100)
    private String idEstadoEfecto;
    @Column(name="nombre")
    private String nombreEstadoEfecto;
    @Column(name="descripcion")
    private String descripcion;
    @Column(name="tipo_buff", length=16)
    private String tipoBuff;
    @Column(name="ruta_imagen")
    private String rutaImagenEstadoEfecto;

    //Class Constructors
    public EstadoEfecto(){
        
    }

    public EstadoEfecto(String idEstadoEfecto, String nombreEstadoEfecto, String descripcion, String tipoBuff, String rutaImagenEstadoEfecto) {
        this.idEstadoEfecto = idEstadoEfecto;
        this.nombreEstadoEfecto = nombreEstadoEfecto;
        this.descripcion = descripcion;
        this.tipoBuff = tipoBuff;
        this.rutaImagenEstadoEfecto = rutaImagenEstadoEfecto;
    }

    //Class Getters and Setters
    public String getIdEstadoEfecto() {
        return this.idEstadoEfecto;
    }

    public void setIdEstadoEfecto(String idEstadoEfecto) {
        this.idEstadoEfecto = idEstadoEfecto;
    }

    public String getNombreEstadoEfecto() {
        return this.nombreEstadoEfecto;
    }

    public void setNombreEstadoEfecto(String nombreEstadoEfecto) {
        this.nombreEstadoEfecto = nombreEstadoEfecto;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipoBuff() {
        return this.tipoBuff;
    }

    public void setTipoBuff(String tipoBuff) {
        this.tipoBuff = tipoBuff;
    }

    public String getRutaImagenEstadoEfecto() {
        return this.rutaImagenEstadoEfecto;
    }

    public void setRutaImagenEstadoEfecto(String rutaImagenEstadoEfecto) {
        this.rutaImagenEstadoEfecto = rutaImagenEstadoEfecto;
    }
}
