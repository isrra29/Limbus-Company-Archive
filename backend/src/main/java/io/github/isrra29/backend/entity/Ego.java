package io.github.isrra29.backend.entity;
//Class imports
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

//Entity declaration
@Entity
@Table(name="ego")
public class Ego {
    //Class Attributes
    @Id
    @Column(name="id_ego")
    private int idEgo;
    @ManyToOne
    @JoinColumn(name="idSinner", nullable = false)
    private Sinner sinner;
    @Column(name="nombre")
    private String nombreEgo;
    @Column(name="rango")
    private String rangoEgo;
    @Column(name="temporada")
    private String temporadaEgo;
    @Column(name="fecha_salida")
    private LocalDate fechaSalidaEgo;
    @Embedded
    private CostesEgo costesEgo;
    @Embedded
    private ResistenciasEgo resistenciasEgo;
    @Column(name="descripcion_uso")
    private String descripcionUsoEgo;
    @Column(name="ruta_imagen")
    private String rutaImagenEgo;
    @Column(name="ruta_retrato")
    private String rutaRetratoEgo;
    @Column(name="ruta_video")
    private String rutaVideoEgo;

    //Class Constructors
    public Ego(){

    }

    public Ego(int idEgo, Sinner sinner, String nombreEgo, String rangoEgo, String temporadaEgo, LocalDate fechaSalidaEgo, CostesEgo costesEgo, ResistenciasEgo resistenciasEgo, String descripcionUsoEgo, String rutaImagenEgo, String rutaRetratoEgo, String rutaVideoEgo) {
        this.idEgo = idEgo;
        this.sinner = sinner;
        this.nombreEgo = nombreEgo;
        this.rangoEgo = rangoEgo;
        this.temporadaEgo = temporadaEgo;
        this.fechaSalidaEgo = fechaSalidaEgo;
        this.costesEgo = costesEgo;
        this.resistenciasEgo = resistenciasEgo;
        this.descripcionUsoEgo = descripcionUsoEgo;
        this.rutaImagenEgo = rutaImagenEgo;
        this.rutaRetratoEgo = rutaRetratoEgo;
        this.rutaVideoEgo = rutaVideoEgo;
    }
    
    //Class Getters and Setters
    public int getIdEgo() {
        return this.idEgo;
    }

    public void setIdEgo(int idEgo) {
        this.idEgo = idEgo;
    }

    public Sinner getSinner() {
        return this.sinner;
    }

    public void setSinner(Sinner sinner) {
        this.sinner = sinner;
    }

    public String getNombreEgo() {
        return this.nombreEgo;
    }

    public void setNombreEgo(String nombreEgo) {
        this.nombreEgo = nombreEgo;
    }

    public String getRangoEgo() {
        return this.rangoEgo;
    }

    public void setRangoEgo(String rangoEgo) {
        this.rangoEgo = rangoEgo;
    }

    public String getTemporadaEgo() {
        return this.temporadaEgo;
    }

    public void setTemporadaEgo(String temporadaEgo) {
        this.temporadaEgo = temporadaEgo;
    }

    public LocalDate getFechaSalidaEgo() {
        return this.fechaSalidaEgo;
    }

    public void setFechaSalidaEgo(LocalDate fechaSalidaEgo) {
        this.fechaSalidaEgo = fechaSalidaEgo;
    }

    public CostesEgo getCostesEgo() {
        return this.costesEgo;
    }

    public void setCostesEgo(CostesEgo costesEgo) {
        this.costesEgo = costesEgo;
    }

    public ResistenciasEgo getResistenciasEgo() {
        return this.resistenciasEgo;
    }

    public void setResistenciasEgo(ResistenciasEgo resistenciasEgo) {
        this.resistenciasEgo = resistenciasEgo;
    }

    public String getDescripcionUsoEgo() {
        return this.descripcionUsoEgo;
    }

    public void setDescripcionUsoEgo(String descripcionUsoEgo) {
        this.descripcionUsoEgo = descripcionUsoEgo;
    }

    public String getRutaImagenEgo() {
        return this.rutaImagenEgo;
    }

    public void setRutaImagenEgo(String rutaImagenEgo) {
        this.rutaImagenEgo = rutaImagenEgo;
    }

    public String getRutaRetratoEgo() {
        return this.rutaRetratoEgo;
    }

    public void setRutaRetratoEgo(String rutaRetratoEgo) {
        this.rutaRetratoEgo = rutaRetratoEgo;
    }

    public String getRutaVideoEgo() {
        return this.rutaVideoEgo;
    }

    public void setRutaVideoEgo(String rutaVideoEgo) {
        this.rutaVideoEgo = rutaVideoEgo;
    }
}
