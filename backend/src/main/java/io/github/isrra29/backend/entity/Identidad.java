package io.github.isrra29.backend.entity;
//File imports
import org.hibernate.type.SqlTypes;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

//Entity declaration
@Entity
@Table(name="identidad")
public class Identidad {
    //Class attributes
    @Id
    @Column(name="id_identidad")
    private int idIdentidad;
    @ManyToOne(optional=false)
    @JoinColumn(name="idSinner", nullable=false)
    private Sinner sinner;
    @Column(name="nombre", nullable = false)
    private String nombreIdentidad;
    @Column(name="rareza")
    private int rarezaIdentidad;
    @Column(name="vida_base")
    private int vidaBaseIdentidad;
    @Column(name="vida_incremento")
    private double vidaIncrementoIdentidad;
    @Column(name="velocidad_min")
    private int velocidadMinimaIdentidad;
    @Column(name="velocidad_max")
    private int velocidadMaximaIdentidad;
    @Column(name="correccion_defensa")
    private int correccionDefensaIdentidad;
    @Column(name="resistencia_slash")
    private int resistenciaSlashIdentidad;
    @Column(name="resistencia_pierce")
    private int resistenciaPierceIdentidad;
    @Column(name="resistencia_blunt")
    private int resistenciaBluntIdentidad;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name="break_sections", columnDefinition="jsonb")
    private String breakSections;
    @Column(name="descripcion_uso")
    private String descripcionUsoIdentidad;
    @Column(name="ruta_imagen")
    private String rutaImagenIdentidad;
    @Column(name="ruta_retrato")
    private String rutaRetratoIdentidad;
    @Column(name="ruta_video")
    private String rutaVideoIdentidad;

    //Class Constructors
    public Identidad(){

    }

    public Identidad(int idIdentidad, Sinner sinner, String nombreIdentidad, int rarezaIdentidad, int vidaBaseIdentidad, double vidaIncrementoIdentidad, int velocidadMinimaIdentidad, int velocidadMaximaIdentidad, int correccionDefensaIdentidad, int resistenciaSlashIdentidad, int resistenciaPierceIdentidad, int resistenciaBluntIdentidad, String breakSections, String descripcionUsoIdentidad, String rutaImagenIdentidad, String rutaRetratoIdentidad, String rutaVideoIdentidad) {
        this.idIdentidad = idIdentidad;
        this.sinner = sinner;
        this.nombreIdentidad = nombreIdentidad;
        this.rarezaIdentidad = rarezaIdentidad;
        this.vidaBaseIdentidad = vidaBaseIdentidad;
        this.vidaIncrementoIdentidad = vidaIncrementoIdentidad;
        this.velocidadMinimaIdentidad = velocidadMinimaIdentidad;
        this.velocidadMaximaIdentidad = velocidadMaximaIdentidad;
        this.correccionDefensaIdentidad = correccionDefensaIdentidad;
        this.resistenciaSlashIdentidad = resistenciaSlashIdentidad;
        this.resistenciaPierceIdentidad = resistenciaPierceIdentidad;
        this.resistenciaBluntIdentidad = resistenciaBluntIdentidad;
        this.breakSections = breakSections;
        this.descripcionUsoIdentidad = descripcionUsoIdentidad;
        this.rutaImagenIdentidad = rutaImagenIdentidad;
        this.rutaRetratoIdentidad = rutaRetratoIdentidad;
        this.rutaVideoIdentidad = rutaVideoIdentidad;
    }

    //Getters and Setters
    public int getIdIdentidad() {
        return this.idIdentidad;
    }

    public void setIdIdentidad(int idIdentidad) {
        this.idIdentidad = idIdentidad;
    }

    public Sinner getSinner() {
        return this.sinner;
    }

    public void setSinner(Sinner sinner) {
        this.sinner = sinner;
    }

    public String getNombreIdentidad() {
        return this.nombreIdentidad;
    }

    public void setNombreIdentidad(String nombreIdentidad) {
        this.nombreIdentidad = nombreIdentidad;
    }

    public int getRarezaIdentidad() {
        return this.rarezaIdentidad;
    }

    public void setRarezaIdentidad(int rarezaIdentidad) {
        this.rarezaIdentidad = rarezaIdentidad;
    }

    public int getVidaBaseIdentidad() {
        return this.vidaBaseIdentidad;
    }

    public void setVidaBaseIdentidad(int vidaBaseIdentidad) {
        this.vidaBaseIdentidad = vidaBaseIdentidad;
    }

    public double getVidaIncrementoIdentidad() {
        return this.vidaIncrementoIdentidad;
    }

    public void setVidaIncrementoIdentidad(double vidaIncrementoIdentidad) {
        this.vidaIncrementoIdentidad = vidaIncrementoIdentidad;
    }

    public int getVelocidadMinimaIdentidad() {
        return this.velocidadMinimaIdentidad;
    }

    public void setVelocidadMinimaIdentidad(int velocidadMinimaIdentidad) {
        this.velocidadMinimaIdentidad = velocidadMinimaIdentidad;
    }

    public int getVelocidadMaximaIdentidad() {
        return this.velocidadMaximaIdentidad;
    }

    public void setVelocidadMaximaIdentidad(int velocidadMaximaIdentidad) {
        this.velocidadMaximaIdentidad = velocidadMaximaIdentidad;
    }

    public int getCorreccionDefensaIdentidad() {
        return this.correccionDefensaIdentidad;
    }

    public void setCorreccionDefensaIdentidad(int correccionDefensaIdentidad) {
        this.correccionDefensaIdentidad = correccionDefensaIdentidad;
    }

    public int getResistenciaSlashIdentidad() {
        return this.resistenciaSlashIdentidad;
    }

    public void setResistenciaSlashIdentidad(int resistenciaSlashIdentidad) {
        this.resistenciaSlashIdentidad = resistenciaSlashIdentidad;
    }

    public int getResistenciaPierceIdentidad() {
        return this.resistenciaPierceIdentidad;
    }

    public void setResistenciaPierceIdentidad(int resistenciaPierceIdentidad) {
        this.resistenciaPierceIdentidad = resistenciaPierceIdentidad;
    }

    public int getResistenciaBluntIdentidad() {
        return this.resistenciaBluntIdentidad;
    }

    public void setResistenciaBluntIdentidad(int resistenciaBluntIdentidad) {
        this.resistenciaBluntIdentidad = resistenciaBluntIdentidad;
    }

    public String getBreakSections() {
        return this.breakSections;
    }

    public void setBreakSections(String breakSections) {
        this.breakSections = breakSections;
    }

    public String getDescripcionUsoIdentidad() {
        return this.descripcionUsoIdentidad;
    }

    public void setDescripcionUsoIdentidad(String descripcionUsoIdentidad) {
        this.descripcionUsoIdentidad = descripcionUsoIdentidad;
    }

    public String getRutaImagenIdentidad() {
        return this.rutaImagenIdentidad;
    }

    public void setRutaImagenIdentidad(String rutaImagenIdentidad) {
        this.rutaImagenIdentidad = rutaImagenIdentidad;
    }

    public String getRutaRetratoIdentidad() {
        return this.rutaRetratoIdentidad;
    }

    public void setRutaRetratoIdentidad(String rutaRetratoIdentidad) {
        this.rutaRetratoIdentidad = rutaRetratoIdentidad;
    }

    public String getRutaVideoIdentidad() {
        return this.rutaVideoIdentidad;
    }

    public void setRutaVideoIdentidad(String rutaVideoIdentidad) {
        this.rutaVideoIdentidad = rutaVideoIdentidad;
    }


}
