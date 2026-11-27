/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 *
 * @author urias
 */
public final class JpaUtil {
    public static final String UNIDAD_PERSISTENCIA = "PlataformaMultimediaPU";

    private static EntityManagerFactory fabrica;

    private JpaUtil() {
    }

    public static synchronized EntityManagerFactory getFabrica() {
        if (fabrica == null || !fabrica.isOpen()) {
            fabrica = Persistence.createEntityManagerFactory(UNIDAD_PERSISTENCIA);
        }
        return fabrica;
    }

    /** Cada operación de un DAO abre su propio EntityManager y lo cierra al terminar. */
    public static EntityManager crearEntityManager() {
        return getFabrica().createEntityManager();
    }

    public static synchronized void cerrar() {
        if (fabrica != null && fabrica.isOpen()) {
            fabrica.close();
        }
    }
}
