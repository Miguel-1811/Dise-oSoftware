/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;

import entidades.Administrador;
import entidades.Usuario;

/**
 *
 * @author urias
 */
public final class Sesion {

    private static Usuario usuarioActual;
    private static Administrador administradorActual;

    private Sesion() {
    }

    public static Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public static void setUsuarioActual(Usuario usuario) {
        usuarioActual = usuario;
        administradorActual = null;
    }

    public static Administrador getAdministradorActual() {
        return administradorActual;
    }

    public static void setAdministradorActual(Administrador administrador) {
        administradorActual = administrador;
        usuarioActual = null;
    }

    public static boolean esAdministrador() {
        return administradorActual != null;
    }

    public static int getIdUsuario() {
        return usuarioActual == null ? 0 : usuarioActual.getIdUsuario();
    }

    public static void cerrar() {
        usuarioActual = null;
        administradorActual = null;
    }
}
