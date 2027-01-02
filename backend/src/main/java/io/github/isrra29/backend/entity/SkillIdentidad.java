package io.github.isrra29.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

//Entity Declaration, as this class is a child class of Skill, it is only used when the discriminator is equal to 'IDENTIDAD'
@Entity
@DiscriminatorValue("IDENTIDAD")
public class SkillIdentidad extends Skill{
    @Column(name="tier")
    private int tierSKill;
    @Column(name="tipo_defensa")
    private String tipoDefensaSkill;
    @ManyToOne(optional=false)
    @JoinColumn(name="id_identidad", nullable=true)
    private Identidad identidad;

    //Class Constructors
    public SkillIdentidad() {
    }
    

    public SkillIdentidad(int tierSKill, String tipoDefensaSkill, Identidad identidad) {
        this.tierSKill = tierSKill;
        this.tipoDefensaSkill = tipoDefensaSkill;
        this.identidad = identidad;
    }

    //Class Getters and Setters
    public int getTierSKill() {
        return this.tierSKill;
    }

    public void setTierSKill(int tierSKill) {
        this.tierSKill = tierSKill;
    }

    public String getTipoDefensaSkill() {
        return this.tipoDefensaSkill;
    }

    public void setTipoDefensaSkill(String tipoDefensaSkill) {
        this.tipoDefensaSkill = tipoDefensaSkill;
    }

    public Identidad getIdentidad() {
        return this.identidad;
    }

    public void setIdentidad(Identidad identidad) {
        this.identidad = identidad;
    }


}
