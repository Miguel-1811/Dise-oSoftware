/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Administrador;
import entidades.Usuario;
import interfaces.IAcceso;
import persistencia.AdministradorDAO;
import persistencia.UsuarioDAO;
import utilidades.Seguridad;

/**
 *
 * @author urias
 */
public class ControlAcceso implements IAcceso {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final AdministradorDAO administradorDAO = new AdministradorDAO();

    @Override
    public Usuario registrarUsuario(String nombre, String apellido, String direccion,
            String correo, String usuario, String contrasena) {
        if (vacio(nombre) || vacio(apellido) || vacio(correo) || vacio(usuario) || vacio(contrasena)) {
            throw new NegocioException("Nombre, apellido, correo, usuario y contraseña son obligatorios.");
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            throw new NegocioException("El correo no tiene un formato válido.");
        }
        if (usuario.trim().length() < 4) {
            throw new NegocioException("El usuario debe tener al menos 4 caracteres.");
        }
        if (contrasena.length() < 6) {
            throw new NegocioException("La contraseña debe tener al menos 6 caracteres.");
        }
        if (usuarioDAO.buscarPorUsuario(usuario.trim()) != null) {
            throw new NegocioException("Ese nombre de usuario ya está registrado.");
        }
        if (usuarioDAO.buscarPorCorreo(correo.trim()) != null) {
            throw new NegocioException("Ese correo ya está registrado.");
        }
        Usuario u = new Usuario(nombre.trim(), apellido.trim(), direccion == null ? "" : direccion.trim(),
                correo.trim(), usuario.trim(), Seguridad.hash(contrasena));
        return usuarioDAO.crear(u);
    }

    @Override
    public Usuario iniciarSesionUsuario(String usuario, String contrasena) {
        if (vacio(usuario) || vacio(contrasena)) {
            throw new NegocioException("Escribe tu usuario y contraseña.");
        }
        Usuario u = usuarioDAO.buscarPorUsuario(usuario.trim());
        if (u == null || !u.getContrasena().equals(Seguridad.hash(contrasena))) {
            throw new NegocioException("Usuario o contraseña incorrectos.");
        }
        return u;
    }

    @Override
    public Administrador iniciarSesionAdministrador(String usuario, String contrasena) {
        if (vacio(usuario) || vacio(contrasena)) {
            throw new NegocioException("Escribe tu usuario y contraseña.");
        }
        Administrador a = administradorDAO.buscarPorUsuario(usuario.trim());
        if (a == null || !a.getContrasena().equals(Seguridad.hash(contrasena))) {
            throw new NegocioException("Usuario o contraseña incorrectos.");
        }
        return a;
    }

    private boolean vacio(String s) {
        return s == null || s.trim().isEmpty();
    }
}
