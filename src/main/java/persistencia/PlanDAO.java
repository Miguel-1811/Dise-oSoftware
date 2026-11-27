/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import entidades.Plan;
import java.util.List;
import jakarta.persistence.EntityManager;
/**
 *
 * @author urias
 */
public class PlanDAO extends DAOGenerico<Plan>{
    
    public PlanDAO() {
        super(Plan.class);
    }

    public List<Plan> listarOrdenados() {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT p FROM Plan p ORDER BY p.precio", Plan.class).getResultList();
        } finally {
            em.close();
        }
    }
}
