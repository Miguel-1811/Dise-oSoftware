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
@Table(name = "configuracion_reproductor")
public class ConfiguracionReproductor implements Serializable{
    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_configuracion")
    private int idConfiguracion;

    @Column(name = "volumen", nullable = false)
    private int volumen;

    @Column(name = "modo_reproduccion", length = 20, nullable = false)
    private String modoReproduccion;

    @OneToOne(optional = false)
    @JoinColumn(name = "id_usuario", nullable = false, unique = true)
    private Usuario usuario;

    public ConfiguracionReproductor() {
    }

    public ConfiguracionReproductor(int volumen, String modoReproduccion) {
        this.volumen = volumen;
        this.modoReproduccion = modoReproduccion;
    }

    public int getIdConfiguracion() {
        return idConfiguracion;
    }

    public void setIdConfiguracion(int idConfiguracion) {
        this.idConfiguracion = idConfiguracion;
    }

    public int getVolumen() {
        return volumen;
    }

    public void setVolumen(int volumen) {
        this.volumen = volumen;
    }

    public String getModoReproduccion() {
        return modoReproduccion;
    }

    public void setModoReproduccion(String modoReproduccion) {
        this.modoReproduccion = modoReproduccion;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return "ConfiguracionReproductor{" + "volumen=" + volumen + ", modoReproduccion=" + modoReproduccion + '}';
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 59 * hash + this.idConfiguracion;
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
        final ConfiguracionReproductor other = (ConfiguracionReproductor) obj;
        return this.idConfiguracion == other.idConfiguracion;
    }
    
    
}
