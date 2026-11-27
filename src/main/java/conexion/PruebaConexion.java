/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conexion;

import entidades.Usuario;
import jakarta.persistence.EntityManager;
import persistencia.UsuarioDAO;

/**
 *
 * @author urias
 */
public class PruebaConexion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Iniciando prueba de conexión con JPA y MySQL...");

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        // 1. Crear un usuario de prueba
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre("Carlos");
        nuevoUsuario.setApellido("Pérez");
        nuevoUsuario.setCorreo("carlos@correo.com");
        nuevoUsuario.setDireccion("Av. Principal 123");
        nuevoUsuario.setUsername("carlosp");
        nuevoUsuario.setContrasena("12345");
        nuevoUsuario.setRol("CLIENTE");

        // 2. Intentar guardarlo en la base de datos
        boolean guardado = usuarioDAO.guardar(nuevoUsuario);

        if (guardado) {
            System.out.println("¡ÉXITO! Conexión establecida y usuario guardado en MySQL.");

            // 3. Probar la consulta (Login)
            Usuario encontrado = usuarioDAO.iniciarSesion("carlosp", "12345");
            if (encontrado != null) {
                System.out.println("Login verificado correctamente para: "
                        + encontrado.getNombre() + " " + encontrado.getApellido()
                        + " (ID generado: " + encontrado.getIdUsuario() + ")");
            } else {
                System.out.println("Se guardó, pero no se pudo recuperar en el login.");
            }
        } else {
            System.out.println("ERROR: No se pudo guardar el usuario. Revisa la consola roja abajo.");
        }
    }

}
