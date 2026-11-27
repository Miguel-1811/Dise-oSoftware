/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import entidades.ContenidoMultimedia;
import java.util.List;
import jakarta.persistence.EntityManager;
/**
 *
 * @author urias
 */
public class ContenidoDAO extends DAOGenerico<ContenidoMultimedia>{
    
    public ContenidoDAO() {
        super(ContenidoMultimedia.class);
    }

    public List<ContenidoMultimedia> listarDisponibles() {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT c FROM ContenidoMultimedia c WHERE c.disponible = true ORDER BY c.titulo", ContenidoMultimedia.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<ContenidoMultimedia> listarPorCategoria(String categoria) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT c FROM ContenidoMultimedia c WHERE c.disponible = true AND c.categoria = :cat ORDER BY c.titulo", ContenidoMultimedia.class)
                    .setParameter("cat", categoria).getResultList();
        } finally {
            em.close();
        }
    }

    public List<String> listarCategorias() {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT DISTINCT c.categoria FROM ContenidoMultimedia c ORDER BY c.categoria", String.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
