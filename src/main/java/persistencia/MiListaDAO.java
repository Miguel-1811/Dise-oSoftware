/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import entidades.ContenidoMultimedia;
import entidades.MiLista;
import java.util.List;
import jakarta.persistence.EntityManager;
/**
 *
 * @author urias
 */
public class MiListaDAO extends DAOGenerico<MiLista>{
    
    public MiListaDAO() {
        super(MiLista.class);
    }

    public MiLista buscar(int idUsuario, int idContenido) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            List<MiLista> r = em.createQuery("SELECT m FROM MiLista m WHERE m.usuario.idUsuario = :u "
                    + "AND m.contenido.idContenido = :c", MiLista.class)
                    .setParameter("u", idUsuario).setParameter("c", idContenido).setMaxResults(1).getResultList();
            return r.isEmpty() ? null : r.get(0);
        } finally {
            em.close();
        }
    }

    public List<ContenidoMultimedia> listarContenidoPorUsuario(int idUsuario) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT m.contenido FROM MiLista m WHERE m.usuario.idUsuario = :u "
                    + "ORDER BY m.fechaRegistro DESC", ContenidoMultimedia.class)
                    .setParameter("u", idUsuario).getResultList();
        } finally {
            em.close();
        }
    }
    
    public void eliminarPorContenido(int idContenido) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM MiLista m WHERE m.contenido.idContenido = :c")
                    .setParameter("c", idContenido).executeUpdate();
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            deshacer(em);
            throw e;
        } finally {
            em.close();
        }
    }
    
    
}
