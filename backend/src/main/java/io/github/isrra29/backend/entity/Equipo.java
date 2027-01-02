package io.github.isrra29.backend.entity;
//File imports
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

//Entity declaration
@Entity
@Table(name="equipo")
public class Equipo {
    //Class Attributes
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id_equipo")
    private int idEquipo;
    @Column(name="nombre")
    private String nombreEquipo;
    @Column(name="descripcion")
    private String descripcionEquipo;
    @Column(name="tipo")
    private String tipoEquipo;
    @Column(name="alias_autor")
    private String aliasAutorEquipo;
    @Column(name="fecha_creacion")
    private LocalDateTime fechaCreacionEquipo;

    //Class constructors
    public Equipo() {

    }

    public Equipo(int idEquipo, String nombreEquipo, String descripcionEquipo, String tipoEquipo, String aliasAutorEquipo, LocalDateTime fechaCreacionEquipo) {
        this.idEquipo = idEquipo;
        this.nombreEquipo = nombreEquipo;
        this.descripcionEquipo = descripcionEquipo;
        this.tipoEquipo = tipoEquipo;
        this.aliasAutorEquipo = aliasAutorEquipo;
        this.fechaCreacionEquipo = fechaCreacionEquipo;
    }

    //Class Getters and Setters
    public int getIdEquipo() {
        return this.idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getNombreEquipo() {
        return this.nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public String getDescripcionEquipo() {
        return this.descripcionEquipo;
    }

    public void setDescripcionEquipo(String descripcionEquipo) {
        this.descripcionEquipo = descripcionEquipo;
    }

    public String getTipoEquipo() {
        return this.tipoEquipo;
    }

    public void setTipoEquipo(String tipoEquipo) {
        this.tipoEquipo = tipoEquipo;
    }

    public String getAliasAutorEquipo() {
        return this.aliasAutorEquipo;
    }

    public void setAliasAutorEquipo(String aliasAutorEquipo) {
        this.aliasAutorEquipo = aliasAutorEquipo;
    }

    public LocalDateTime getFechaCreacionEquipo() {
        return this.fechaCreacionEquipo;
    }

    public void setFechaCreacionEquipo(LocalDateTime fechaCreacionEquipo) {
        this.fechaCreacionEquipo = fechaCreacionEquipo;
    }
    
}
