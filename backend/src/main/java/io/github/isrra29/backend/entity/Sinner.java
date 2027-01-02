package io.github.isrra29.backend.entity;
//File imports
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//Entity declaration
@Entity
@Table(name="sinner")
public class Sinner {
    //Class Attributes
    @Id
    @Column(name="id_sinner")
    private int idSinner;
    @Column(name="nombre_sinner", length=100, nullable=false, unique=true)
    private String nombreSinner;
    @Column(name="frase_sinner")
    private String fraseSinner;
    @Column(name="ruta_logo_sinner")
    private String rutaLogoSinner;

    //Class Constructors
    public Sinner() {
    }

    public Sinner(int idSinner, String nombreSinner, String fraseSinner, String rutaLogoSinner) {
        this.idSinner = idSinner;
        this.nombreSinner = nombreSinner;
        this.fraseSinner = fraseSinner;
        this.rutaLogoSinner = rutaLogoSinner;
    }

    //Class Getters and Setters
    public int getIdSinner() {
        return this.idSinner;
    }

    public void setIdSinner(int idSinner) {
        this.idSinner = idSinner;
    }

    public String getNombreSinner() {
        return this.nombreSinner;
    }

    public void setNombreSinner(String nombreSinner) {
        this.nombreSinner = nombreSinner;
    }

    public String getFraseSinner() {
        return this.fraseSinner;
    }

    public void setFraseSinner(String fraseSinner) {
        this.fraseSinner = fraseSinner;
    }

    public String getRutaLogoSinner() {
        return this.rutaLogoSinner;
    }

    public void setRutaLogoSinner(String rutaLogoSinner) {
        this.rutaLogoSinner = rutaLogoSinner;
    }


}
