/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import entidades.Perfil;
import java.util.List;
import jakarta.persistence.EntityManager;
/**
 *
 * @author urias
 */
public class PerfilDAO extends DAOGenerico<Perfil>{
    
    public PerfilDAO() {
        super(Perfil.class);
    }

    
    public List<Perfil> listarPorUsuario(int idUsuario) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT p FROM Perfil p WHERE p.usuario.idUsuario = :id ORDER BY p.nombre", Perfil.class)
                    .setParameter("id", idUsuario).getResultList();
        } finally {
            em.close();
        }
    }
}
