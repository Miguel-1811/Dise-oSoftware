/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import jakarta.persistence.EntityManager;
import java.util.List;

/**
 *
 * @author urias
 */
public abstract class DAOGenerico<T> {
    
    protected final Class<T> clase;

    protected DAOGenerico(Class<T> clase) {
        this.clase = clase;
    }

    public T crear(T entidad) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entidad);
            em.getTransaction().commit();
            return entidad;
        } catch (RuntimeException e) {
            deshacer(em);
            throw e;
        } finally {
            em.close();
        }
    }

    public T actualizar(T entidad) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            em.getTransaction().begin();
            T guardada = em.merge(entidad);
            em.getTransaction().commit();
            return guardada;
        } catch (RuntimeException e) {
            deshacer(em);
            throw e;
        } finally {
            em.close();
        }
    }

    public void eliminar(Object id) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            em.getTransaction().begin();
            T entidad = em.find(clase, id);
            if (entidad != null) {
                em.remove(entidad);
            }
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            deshacer(em);
            throw e;
        } finally {
            em.close();
        }
    }

    public T buscarPorId(Object id) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.find(clase, id);
        } finally {
            em.close();
        }
    }

    public List<T> listar() {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT e FROM " + clase.getSimpleName() + " e", clase).getResultList();
        } finally {
            em.close();
        }
    }

    public long contar() {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("SELECT COUNT(e) FROM " + clase.getSimpleName() + " e", Long.class).getSingleResult();
        } finally {
            em.close();
        }
    }

    protected void deshacer(EntityManager em) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
    }
}
