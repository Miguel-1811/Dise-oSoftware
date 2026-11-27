/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import entidades.Cancion;
import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
/**
 *
 * @author urias
 */
public class CancionDAO extends DAOGenerico<Cancion>{
    
    public CancionDAO(Class<Cancion> clase) {
        super(clase);
    }
    
    public List<Cancion> buscar(String texto) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT c FROM Cancion c WHERE LOWER(c.titulo) LIKE :t "
                    + "OR LOWER(c.artista.nombre) LIKE :t ORDER BY c.titulo", Cancion.class)
                    .setParameter("t", "%" + texto.trim().toLowerCase() + "%").getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Cancion> filtrar(String genero, String artista) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            boolean g = genero != null && !genero.trim().isEmpty();
            boolean a = artista != null && !artista.trim().isEmpty();
            String jpql = "SELECT c FROM Cancion c WHERE 1 = 1"
                    + (g ? " AND c.genero = :g" : "")
                    + (a ? " AND c.artista.nombre = :a" : "") + " ORDER BY c.titulo";
            TypedQuery<Cancion> q = em.createQuery(jpql, Cancion.class);
            if (g) {
                q.setParameter("g", genero);
            }
            if (a) {
                q.setParameter("a", artista);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<String> listarGeneros() {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT DISTINCT c.genero FROM Cancion c ORDER BY c.genero", String.class).getResultList();
        } finally {
            em.close();
        }
    }
}
