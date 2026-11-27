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
import java.util.Date;
import java.util.List;
/**
 *
 * @author urias
 */
@Entity
@Table(name = "miLista", uniqueConstraints = @UniqueConstraint(columnNames = {"id_usuario","id_contenido"}))
public class MiLista implements Serializable{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mi_lista")
    private int idMiLista;

    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_registro")
    private Date fechaRegistro;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_contenido", nullable = false)
    private ContenidoMultimedia contenido;

    public MiLista() {
    }

    public MiLista(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public int getIdMiLista() {
        return idMiLista;
    }

    public void setIdMiLista(int idMiLista) {
        this.idMiLista = idMiLista;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public ContenidoMultimedia getContenido() {
        return contenido;
    }

    public void setContenido(ContenidoMultimedia contenido) {
        this.contenido = contenido;
    }

    @Override
    public String toString() {
        return "MiLista{" + "idMiLista=" + idMiLista + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 23 * hash + this.idMiLista;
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
        final MiLista other = (MiLista) obj;
        return this.idMiLista == other.idMiLista;
    }
    
    
}
