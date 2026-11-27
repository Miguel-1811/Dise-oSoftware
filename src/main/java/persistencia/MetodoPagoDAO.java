/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import entidades.MetodoPago;
import java.util.List;
import jakarta.persistence.EntityManager;
/**
 *
 * @author urias
 */
public class MetodoPagoDAO extends DAOGenerico<MetodoPago>{
    
    public MetodoPagoDAO() {
        super(MetodoPago.class);
    }

    public List<MetodoPago> listarPorUsuario(int idUsuario) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT m FROM MetodoPago m WHERE m.usuario.idUsuario = :id ORDER BY m.idMetodo", MetodoPago.class)
                    .setParameter("id", idUsuario).getResultList();
        } finally {
            em.close();
        }
    }
}
