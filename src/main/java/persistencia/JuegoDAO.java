/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import entidades.Juego;
import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
/**
 *
 * @author urias
 */
public class JuegoDAO extends DAOGenerico<Juego>{
    
    public JuegoDAO() {
        super(Juego.class);
    }

    /** Busca por texto en el nombre y, opcionalmente, por género (null o vacío = todos). */
    public List<Juego> buscar(String texto, String genero) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            boolean hayGenero = genero != null && !genero.trim().isEmpty();
            String jpql = "SELECT j FROM Juego j WHERE LOWER(j.nombre) LIKE :texto"
                    + (hayGenero ? " AND j.genero = :genero" : "") + " ORDER BY j.nombre";
            TypedQuery<Juego> q = em.createQuery(jpql, Juego.class);
            q.setParameter("texto", "%" + (texto == null ? "" : texto.trim().toLowerCase()) + "%");
            if (hayGenero) {
                q.setParameter("genero", genero);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<String> listarGeneros() {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT DISTINCT j.genero FROM Juego j ORDER BY j.genero", String.class).getResultList();
        } finally {
            em.close();
        }
    }
}
