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
@Table(name = "contenidoMultimedia")
public class ContenidoMultimedia implements Serializable{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_contenido")
    private int idContenido;

    @Column(name = "titulo", length = 100, nullable = false)
    private String titulo;

    @Column(name = "categoria", length = 40, nullable = false)
    private String categoria;

    @Column(name = "descripcion", length = 500)
    private String descripcion;

    @Column(name = "url_video", length = 255)
    private String urlVideo;

    @Column(name = "disponible", nullable = false)
    private boolean disponible;

    public ContenidoMultimedia() {
    }

    public ContenidoMultimedia(String titulo, String categoria, String descripcion, String urlVideo, boolean disponible) {
        this.titulo = titulo;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.urlVideo = urlVideo;
        this.disponible = disponible;
    }

    public int getIdContenido() {
        return idContenido;
    }

    public void setIdContenido(int idContenido) {
        this.idContenido = idContenido;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUrlVideo() {
        return urlVideo;
    }

    public void setUrlVideo(String urlVideo) {
        this.urlVideo = urlVideo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "ContenidoMultimedia{" + "titulo=" + titulo + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 67 * hash + this.idContenido;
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
        final ContenidoMultimedia other = (ContenidoMultimedia) obj;
        return this.idContenido == other.idContenido;
    }
    
    
}
