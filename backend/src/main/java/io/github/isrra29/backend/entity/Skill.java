package io.github.isrra29.backend.entity;
//Class Imports
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

//Entity Declaration
@Entity
@Table(name="skill")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_skill", discriminatorType = DiscriminatorType.STRING)
public abstract class Skill {
    //Class Attributes
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_skill")
    private int idSkill;
    @Column(name="clave_importacion")
    private String claveImportacion;
    @Column(name="tipo_skill")
    private String tipoSkill;
    @ManyToOne
    @JoinColumn(name="id_Identidad", nullable=true)
    private Identidad identidad;
    @ManyToOne(optional=true)
    @JoinColumn(name="id_ego", nullable=true)
    private Ego ego;
    @Column(name="nombre")
    private String nombreSkill;
    @Column(name="afinidad")
    private String afinidadSkill;
    @Column(name="tipo_ataque")
    private String tipoAtaqueSKill;
    @Column(name="peso_ataque")
    private int attackWeightSkill;
    @Column(name="poder_base")
    private int basePowerSkill;
    @Column(name="poder_moneda")
    private int coinPowerSkill;
    @Column(name="descripcion")
    private String descripcionSkill;
    @Column(name="ruta_icono")
    private String rutaIconoSkill;
    @Column(name="icono_id")
    private String idIconoSKill;


    //Class Constructors
    protected Skill() {
    }


    protected Skill(int idSkill, String claveImportacion, String tipoSkill, Identidad identidad, Ego ego, String nombreSkill, String afinidadSkill, String tipoAtaqueSKill, int attackWeightSkill, int basePowerSkill, int coinPowerSkill, String descripcionSkill, String rutaIconoSkill, String idIconoSKill) {
        this.idSkill = idSkill;
        this.claveImportacion = claveImportacion;
        this.tipoSkill = tipoSkill;
        this.identidad = identidad;
        this.ego = ego;
        this.nombreSkill = nombreSkill;
        this.afinidadSkill = afinidadSkill;
        this.tipoAtaqueSKill = tipoAtaqueSKill;
        this.attackWeightSkill = attackWeightSkill;
        this.basePowerSkill = basePowerSkill;
        this.coinPowerSkill = coinPowerSkill;
        this.descripcionSkill = descripcionSkill;
        this.rutaIconoSkill = rutaIconoSkill;
        this.idIconoSKill = idIconoSKill;
    }

    //Class Getters and Setters
    public int getIdSkill() {
        return this.idSkill;
    }

    public void setIdSkill(int idSkill) {
        this.idSkill = idSkill;
    }

    public String getClaveImportacion() {
        return this.claveImportacion;
    }

    public void setClaveImportacion(String claveImportacion) {
        this.claveImportacion = claveImportacion;
    }

    public String getTipoSkill() {
        return this.tipoSkill;
    }

    public void setTipoSkill(String tipoSkill) {
        this.tipoSkill = tipoSkill;
    }

    public Identidad getIdentidad() {
        return this.identidad;
    }

    public void setIdentidad(Identidad identidad) {
        this.identidad = identidad;
    }

    public Ego getEgo() {
        return this.ego;
    }

    public void setEgo(Ego ego) {
        this.ego = ego;
    }

    public String getNombreSkill() {
        return this.nombreSkill;
    }

    public void setNombreSkill(String nombreSkill) {
        this.nombreSkill = nombreSkill;
    }

    public String getAfinidadSkill() {
        return this.afinidadSkill;
    }

    public void setAfinidadSkill(String afinidadSkill) {
        this.afinidadSkill = afinidadSkill;
    }

    public String getTipoAtaqueSKill() {
        return this.tipoAtaqueSKill;
    }

    public void setTipoAtaqueSKill(String tipoAtaqueSKill) {
        this.tipoAtaqueSKill = tipoAtaqueSKill;
    }

    public int getAttackWeightSkill() {
        return this.attackWeightSkill;
    }

    public void setAttackWeightSkill(int attackWeightSkill) {
        this.attackWeightSkill = attackWeightSkill;
    }

    public int getBasePowerSkill() {
        return this.basePowerSkill;
    }

    public void setBasePowerSkill(int basePowerSkill) {
        this.basePowerSkill = basePowerSkill;
    }

    public int getCoinPowerSkill() {
        return this.coinPowerSkill;
    }

    public void setCoinPowerSkill(int coinPowerSkill) {
        this.coinPowerSkill = coinPowerSkill;
    }

    public String getDescripcionSkill() {
        return this.descripcionSkill;
    }

    public void setDescripcionSkill(String descripcionSkill) {
        this.descripcionSkill = descripcionSkill;
    }

    public String getRutaIconoSkill() {
        return this.rutaIconoSkill;
    }

    public void setRutaIconoSkill(String rutaIconoSkill) {
        this.rutaIconoSkill = rutaIconoSkill;
    }

    public String getIdIconoSKill() {
        return this.idIconoSKill;
    }

    public void setIdIconoSKill(String idIconoSKill) {
        this.idIconoSKill = idIconoSKill;
    }

}
