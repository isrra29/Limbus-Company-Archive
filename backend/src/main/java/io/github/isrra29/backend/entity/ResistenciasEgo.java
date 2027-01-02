package io.github.isrra29.backend.entity;

import java.util.Arrays;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Arrays;
import java.util.List;

//Embedded Class, this will allow the Ego class to obtain the Sin Affinities resistences values as an Array
@Embeddable
public class ResistenciasEgo {
    //Class Attributtes
    @Column(name="resitencia_ira")
    private Integer wrath;
    @Column(name="resitencia_lujuria")
    private Integer lust;
    @Column(name="resitencia_pereza")
    private Integer sloth;
    @Column(name="resitencia_gula")
    private Integer gluttony;
    @Column(name="resitencia_melancolia")
    private Integer gloom;
    @Column (name="resitencia_orgullo")
    private Integer pride;
    @Column(name="resitencia_envidia")
    private Integer envy;

    //Class Constructors
    public ResistenciasEgo(){

    }

    public ResistenciasEgo(Integer wrath, Integer lust, Integer sloth, Integer gluttony, Integer gloom, Integer pride, Integer envy) {
        this.wrath = wrath;
        this.lust = lust;
        this.sloth = sloth;
        this.gluttony = gluttony;
        this.gloom = gloom;
        this.pride = pride;
        this.envy = envy;
    }

    //Class Getters and Setters
    public Integer getWrath() {
        return this.wrath;
    }

    public void setWrath(Integer wrath) {
        this.wrath = wrath;
    }

    public Integer getLust() {
        return this.lust;
    }

    public void setLust(Integer lust) {
        this.lust = lust;
    }

    public Integer getSloth() {
        return this.sloth;
    }

    public void setSloth(Integer sloth) {
        this.sloth = sloth;
    }

    public Integer getGluttony() {
        return this.gluttony;
    }

    public void setGluttony(Integer gluttony) {
        this.gluttony = gluttony;
    }

    public Integer getGloom() {
        return this.gloom;
    }

    public void setGloom(Integer gloom) {
        this.gloom = gloom;
    }

    public Integer getPride() {
        return this.pride;
    }

    public void setPride(Integer pride) {
        this.pride = pride;
    }

    public Integer getEnvy() {
        return this.envy;
    }

    public void setEnvy(Integer envy) {
        this.envy = envy;
    }

    //Return the values of the Class as an Array
    public List<Integer> comoLista() {
        return Arrays.asList(wrath, lust, sloth, gluttony, gloom, pride, envy);
    }
}
