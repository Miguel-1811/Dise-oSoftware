/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
/**
 *
 * @author urias
 */
public class conexionJPA {
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory(
                    "MiUnidadPersistencia"
            );

    public static EntityManager getEntityManager() {

        return emf.createEntityManager();

    }

    public static void cerrarConexion() {

        if (emf.isOpen()) {
            emf.close();
        }

    }
}
