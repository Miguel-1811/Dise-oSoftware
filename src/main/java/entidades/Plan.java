/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author urias
 */
@Entity
@Table(name = "plan")
public class Plan implements Serializable{
    
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_plan")
    private int idPlan;
    
    @Column(name = "nombre", length = 40, nullable =false)
    private String nombre;
    
    @Column(name = "tipo", length = 30, nullable = false)
    private String tipo;
    
    @Column(name = "precio", nullable =false)
    private double precio;
    
    @Column(name = "duracion", nullable = false)
    private int duracion;
    
    @Column(name = "beneficios", length = 255)
    private String beneficios;
    
    public Plan() {
    }

    public Plan(String nombre, String tipo, double precio, int duracion, String beneficios) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.duracion = duracion;
        this.beneficios = beneficios;
    }

    public int getIdPlan() {
        return idPlan;
    }

    public void setIdPlan(int idPlan) {
        this.idPlan = idPlan;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(String beneficios) {
        this.beneficios = beneficios;
    }

    @Override
    public String toString() {
        return "Plan{" + "nombre=" + nombre + ", precio=" + precio + ", duracion=" + duracion + '}';
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 61 * hash + this.idPlan;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Plan other = (Plan) obj;
        return this.idPlan == other.idPlan;
    }
    
    
}
