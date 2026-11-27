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
@Table(name = "metodoPago")
public class MetodoPago implements Serializable{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_metodo")
    private int idMetodo;

    @Column(name = "tipo", length = 30, nullable = false)
    private String tipo;

    @Column(name = "referencia_enmascarada", length = 30, nullable = false)
    private String referenciaEnmascarada;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    public MetodoPago() {
    }

    public MetodoPago(String tipo, String referenciaEnmascarada) {
        this.tipo = tipo;
        this.referenciaEnmascarada = referenciaEnmascarada;
    }

    public int getIdMetodo() {
        return idMetodo;
    }

    public void setIdMetodo(int idMetodo) {
        this.idMetodo = idMetodo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getReferenciaEnmascarada() {
        return referenciaEnmascarada;
    }

    public void setReferenciaEnmascarada(String referenciaEnmascarada) {
        this.referenciaEnmascarada = referenciaEnmascarada;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return "MetodoPago{" + "tipo=" + tipo + ", referenciaEnmascarada=" + referenciaEnmascarada + '}';
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 73 * hash + this.idMetodo;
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
        final MetodoPago other = (MetodoPago) obj;
        return this.idMetodo == other.idMetodo;
    }
    
    
}
