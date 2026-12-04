/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conexion;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import persistencia.DatosIniciales;
import persistencia.JpaUtil;
import presentacion.PantallaLogin1;

/**
 *
 * @author urias
 */
public class PruebaConexion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                JpaUtil.getFabrica();           // crea la conexión y las tablas si no existen
                DatosIniciales.cargar();        // solo inserta si las tablas están vacías
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "No se pudo conectar con la base de datos.\n"
                        + "Error en la contraseña o usuario de la base de datos"
                        + "datos incorrectos en la clase META-INF" + e.getMessage(),
                        "Error en la conexión", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Runtime.getRuntime().addShutdownHook(new Thread(JpaUtil::cerrar));
            new PantallaLogin1().setVisible(true);
        });
    }

}
