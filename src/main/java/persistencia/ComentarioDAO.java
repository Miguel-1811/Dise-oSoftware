/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import entidades.Comentario;
import java.util.List;
import jakarta.persistence.EntityManager;
/**
 *
 * @author urias
 */
public class ComentarioDAO extends DAOGenerico<Comentario>{
    
    public ComentarioDAO() {
        super(Comentario.class);
    }

    public List<Comentario> listarPorJuego(int idJuego) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT c FROM Comentario c WHERE c.juego.idJuego = :id ORDER BY c.fecha DESC", Comentario.class)
                    .setParameter("id", idJuego).getResultList();
        } finally {
            em.close();
        }
    }
}
