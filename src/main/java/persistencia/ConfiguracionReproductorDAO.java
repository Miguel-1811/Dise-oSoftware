/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import entidades.Cancion;
import entidades.ConfiguracionReproductor;
import java.util.List;
import jakarta.persistence.EntityManager;
/**
 *
 * @author urias
 */
public class ConfiguracionReproductorDAO extends DAOGenerico<ConfiguracionReproductor>{
    
    public ConfiguracionReproductorDAO() {
        super(ConfiguracionReproductor.class);
    }
    
    public ConfiguracionReproductor buscarPorUsuario(int idUsuario) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            List<ConfiguracionReproductor> r = em.createQuery("SELECT c FROM ConfiguracionReproductor c "
                    + "WHERE c.usuario.idUsuario = :id", ConfiguracionReproductor.class)
                    .setParameter("id", idUsuario).setMaxResults(1).getResultList();
            return r.isEmpty() ? null : r.get(0);
        } finally {
            em.close();
        }
    }
}
