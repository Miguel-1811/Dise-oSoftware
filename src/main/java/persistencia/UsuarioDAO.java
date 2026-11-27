/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import conexion.conexionJPA;
import entidades.Juego;
import entidades.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import java.util.List;


/**
 *
 * @author urias
 */
public class UsuarioDAO extends DAOGenerico<Usuario>{
    public UsuarioDAO() {
        super(Usuario.class);
    }

    public Usuario buscarPorUsuario(String usuario) {
        return buscarUno("SELECT u FROM Usuario u WHERE u.usuario = :v", usuario);
    }

    public Usuario buscarPorCorreo(String correo) {
        return buscarUno("SELECT u FROM Usuario u WHERE u.correo = :v", correo);
    }

    private Usuario buscarUno(String jpql, String valor) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            List<Usuario> r = em.createQuery(jpql, Usuario.class).setParameter("v", valor).setMaxResults(1).getResultList();
            return r.isEmpty() ? null : r.get(0);
        } finally {
            em.close();
        }
    }

    
    //Este metodo es apra los juego ya jugados por el suuario
    public List<Juego> listarJuegosJugados(int idUsuario) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT j FROM Usuario u JOIN u.juegosJugados j "
                    + "WHERE u.idUsuario = :id ORDER BY j.nombre", Juego.class)
                    .setParameter("id", idUsuario).getResultList();
        } finally {
            em.close();
        }
    }

    
    //Se agrega el juego al historial del usuario
    public void registrarJuegoJugado(int idUsuario, int idJuego) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            em.getTransaction().begin();
            Usuario u = em.find(Usuario.class, idUsuario);
            Juego j = em.find(Juego.class, idJuego);
            if (u != null && j != null && !u.getJuegosJugados().contains(j)) {
                u.getJuegosJugados().add(j);
            }
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            deshacer(em);
            throw e;
        } finally {
            em.close();
        }
    }
}
