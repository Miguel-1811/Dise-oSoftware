/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import entidades.Pago;
import java.util.Date;
import java.util.List;
import jakarta.persistence.EntityManager;
/**
 *
 * @author urias
 */
public class PagoDAO extends DAOGenerico<Pago>{
    
    public PagoDAO() {
        super(Pago.class);
    }

    public List<Pago> listarPorUsuario(int idUsuario) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT p FROM Pago p WHERE p.suscripcion.usuario.idUsuario = :id "
                    + "ORDER BY p.fecha DESC", Pago.class)
                    .setParameter("id", idUsuario).getResultList();
        } finally {
            em.close();
        }
    }

    /** Pagos del usuario entre dos fechas (ambas incluidas). */
    public List<Pago> listarPorUsuarioYFechas(int idUsuario, Date desde, Date hasta) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT p FROM Pago p WHERE p.suscripcion.usuario.idUsuario = :id "
                    + "AND p.fecha >= :desde AND p.fecha < :hasta ORDER BY p.fecha DESC", Pago.class)
                    .setParameter("id", idUsuario)
                    .setParameter("desde", desde)
                    .setParameter("hasta", hasta)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public long contarPorMetodo(int idMetodo) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT COUNT(p) FROM Pago p WHERE p.metodoPago.idMetodo = :id", Long.class)
                    .setParameter("id", idMetodo).getSingleResult();
        } finally {
            em.close();
        }
    }
}
