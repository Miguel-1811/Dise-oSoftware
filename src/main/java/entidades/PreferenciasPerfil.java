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
@Table(name = "PreferenciasPerfil")
public class PreferenciasPerfil implements Serializable{
    
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_preferencias")
    private int idPreferencias;
    
    @Column(name = "idioma", length = 30, nullable = false)
    private String idioma;
    
    
    @Column(name= "genero_preferido, length = 40")
    private String generoPreferido;

    public PreferenciasPerfil() {
    }

    public PreferenciasPerfil(String idioma, String generoPreferido) {
        this.idioma = idioma;
        this.generoPreferido = generoPreferido;
    }

    public int getIdPreferencias() {
        return idPreferencias;
    }

    public void setIdPreferencias(int idPreferencias) {
        this.idPreferencias = idPreferencias;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idiioma) {
        this.idioma = idiioma;
    }

    public String getGeneroPreferido() {
        return generoPreferido;
    }

    public void setGeneroPreferido(String generoPreferido) {
        this.generoPreferido = generoPreferido;
    }

    @Override
    public String toString() {
        return "PreferenciasPerfil{" + "idiioma=" + idioma + ", generoPreferido=" + generoPreferido + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 41 * hash + this.idPreferencias;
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
        final PreferenciasPerfil other = (PreferenciasPerfil) obj;
        return this.idPreferencias == other.idPreferencias;
    }
    
    
}
