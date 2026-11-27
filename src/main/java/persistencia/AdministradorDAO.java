/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import entidades.Administrador;
import java.util.List;
import jakarta.persistence.EntityManager;

/**
 *
 * @author urias
 */
public class AdministradorDAO extends DAOGenerico<Administrador>{
    
    public AdministradorDAO() {
        super(Administrador.class);
    }
    
    public Administrador buscarPorUsuario(String usuario) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            List<Administrador> r = em.createQuery("SELECT a FROM Administrador a WHERE a.usuario = :v", Administrador.class)
                    .setParameter("v", usuario).setMaxResults(1).getResultList();
            return r.isEmpty() ? null : r.get(0);
        } finally {
            em.close();
        }
    }
}
