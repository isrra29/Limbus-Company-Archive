package io.github.isrra29.backend.entity;
//Class Imports
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.DiscriminatorValue;

//Entity declaration, as this class is a child class of Skill, it is only used when the discriminator is 'EGO'
@Entity
@DiscriminatorValue("EGO")
public class SkillEgo extends Skill{
    @Column(name="tipo_ego_skill")
    private String tipoEgoSKill;
    @Column(name="coste_sp")
    private int costeSanidadSkill;
    @ManyToOne(optional=false)
    @JoinColumn(name="id_ego", nullable=true)
    private Ego ego;

    //Class Constructors
    public SkillEgo() {
    }


    public SkillEgo(String tipoEgoSKill, int costeSanidadSkill, Ego ego) {
        this.tipoEgoSKill = tipoEgoSKill;
        this.costeSanidadSkill = costeSanidadSkill;
        this.ego = ego;
    }

    //Class Getters and Setters
    public String getTipoEgoSKill() {
        return this.tipoEgoSKill;
    }

    public void setTipoEgoSKill(String tipoEgoSKill) {
        this.tipoEgoSKill = tipoEgoSKill;
    }

    public int getCosteSanidadSkill() {
        return this.costeSanidadSkill;
    }

    public void setCosteSanidadSkill(int costeSanidadSkill) {
        this.costeSanidadSkill = costeSanidadSkill;
    }

    public Ego getEgo() {
        return this.ego;
    }

    public void setEgo(Ego ego) {
        this.ego = ego;
    }


}
