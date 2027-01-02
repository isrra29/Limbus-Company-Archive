package io.github.isrra29.backend.entity;

//File imports
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Column;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

//Entity Declaration
@Entity
@Table(name="moneda")
public class Moneda {
    //Class Attributes
    //In this class, EmbeddedId is used instead of the regular Id annotation as it allows for a better compound primary key
    @EmbeddedId
    private MonedaId id;
    @MapsId("idSkill")
    @ManyToOne(optional=false)
    @JoinColumn(name="id_skill", nullable = false)
    private Skill skill;
    @Column(name="tipo", length=40)
    private String tipo;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name="efectos", columnDefinition = "jsonb")
    private String efectos;

    //Class Constructors
    public Moneda() {
    }

    
    public Moneda(MonedaId id, Skill skill, String tipo, String efectos) {
        this.id = id;
        this.skill = skill;
        this.tipo = tipo;
        this.efectos = efectos;
    }

    //Class Getters and Setters
    public MonedaId getId() {
        return this.id;
    }

    public void setId(MonedaId id) {
        this.id = id;
    }

    public Skill getSkill() {
        return this.skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEfectos() {
        return this.efectos;
    }

    public void setEfectos(String efectos) {
        this.efectos = efectos;
    }
}
