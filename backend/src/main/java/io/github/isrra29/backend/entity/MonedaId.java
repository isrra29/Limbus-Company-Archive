package io.github.isrra29.backend.entity;


//File imports
import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

//Embeddable declaration, this class will be used for code and reading efficiency in the 'Moneda' Class
@Embeddable
public class MonedaId implements Serializable {
    //Class attributes
    @Column(name="id_skill")
    private int idSkill;

    @Column(name="posicion")
    private int posicion;

    //Class Constructors
    public MonedaId() {

    }

    public MonedaId(int idSKill, int posicion) {
        this.idSkill = idSKill;
        this.posicion = posicion;
    }

    //Class Getters and Setters
    public int getIdSkill() {
        return this.idSkill;
    }

    public void setIdSkill(int idSkill) {
        this.idSkill = idSkill;
    }

    public int getPosicion() {
        return this.posicion;
    }

    public void setPosicion(int posicion) {
        this.posicion = posicion;
    }

    //Class equals and hashCode, needed for the compound primary key in 'Moneda' Class
    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }

        if (!(objeto instanceof MonedaId)) {
            return false;
        }

        MonedaId otra = (MonedaId) objeto;

        return Objects.equals(idSkill, otra.idSkill) && Objects.equals(posicion, otra.posicion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idSkill, posicion);
    }

}
