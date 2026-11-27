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
@Table(name = "Perfil")
public class Perfil implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_perfil")
    private int idPerfil;

    @Column(name = "nombre", length = 40, nullable = false)
    private String nombre;

    @Column(name = "avater", length = 100)
    private String avatar;

    @Column(name = "idioma", length = 30, nullable = false)
    private String idioma;

    @Column(name = "infantil", nullable = false)
    private boolean infantil;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "id_preferencias")
    private PreferenciasPerfil preferencias;

    public Perfil() {
    }

    public Perfil(String nombre, String avatar, String idioma, boolean infantil, Usuario usuario, PreferenciasPerfil preferencias) {
        this.nombre = nombre;
        this.avatar = avatar;
        this.idioma = idioma;
        this.infantil = infantil;
        this.usuario = usuario;
        this.preferencias = preferencias;
    }

    public int getIdPerfil() {
        return idPerfil;
    }

    public void setIdPerfil(int idPerfil) {
        this.idPerfil = idPerfil;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public boolean isInfantil() {
        return infantil;
    }

    public void setInfantil(boolean infantil) {
        this.infantil = infantil;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public PreferenciasPerfil getPreferencias() {
        return preferencias;
    }

    public void setPreferencias(PreferenciasPerfil preferencias) {
        this.preferencias = preferencias;
    }

    @Override
    public String toString() {
        return "Perfil{" + "nombre=" + nombre + '}';
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 79 * hash + this.idPerfil;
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
        final Perfil other = (Perfil) obj;
        return this.idPerfil == other.idPerfil;
    }
    
    
}
