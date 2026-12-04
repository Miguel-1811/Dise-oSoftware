/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Administrador;
import entidades.Usuario;

/**
 *
 * @author urias
 */
public interface IAcceso {

    Usuario registrarUsuario(String nombre, String apellido, String direccion,
            String correo, String usuario, String contrasena);

    Usuario iniciarSesionUsuario(String usuario, String contrasena);

    Administrador iniciarSesionAdministrador(String usuario, String contrasena);
}
