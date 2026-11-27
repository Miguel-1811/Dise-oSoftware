/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import entidades.Suscripcion;
import java.util.List;
import jakarta.persistence.EntityManager;
/**
 *
 * @author urias
 */
public class SuscripcionDAO extends DAOGenerico<Suscripcion>{
    
    public SuscripcionDAO() {
        super(Suscripcion.class);
    }

    /** La suscripción más reciente del usuario (o null si nunca ha tenido una). */
    public Suscripcion buscarUltimaPorUsuario(int idUsuario) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            List<Suscripcion> r = em.createQuery("SELECT s FROM Suscripcion s WHERE s.usuario.idUsuario = :id "
                    + "ORDER BY s.idSuscripcion DESC", Suscripcion.class)
                    .setParameter("id", idUsuario).setMaxResults(1).getResultList();
            return r.isEmpty() ? null : r.get(0);
        } finally {
            em.close();
        }
    }

    public List<Suscripcion> listarPorUsuario(int idUsuario) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT s FROM Suscripcion s WHERE s.usuario.idUsuario = :id "
                    + "ORDER BY s.idSuscripcion DESC", Suscripcion.class)
                    .setParameter("id", idUsuario).getResultList();
        } finally {
            em.close();
        }
    }
}
