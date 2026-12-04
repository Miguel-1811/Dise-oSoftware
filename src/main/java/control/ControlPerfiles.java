/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Perfil;
import entidades.PreferenciasPerfil;
import entidades.Usuario;
import interfaces.IPerfiles;
import java.util.List;
import persistencia.PerfilDAO;
import persistencia.UsuarioDAO;

/**
 *
 * @author urias
 */
public class ControlPerfiles implements IPerfiles {

    private final PerfilDAO perfilDAO = new PerfilDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    public List<Perfil> consultarPerfiles(int idUsuario) {
        return perfilDAO.listarPorUsuario(idUsuario);
    }

    @Override
    public Perfil agregarPerfil(int idUsuario, String nombre, String avatar, String idioma, boolean infantil) {
        validarDatos(nombre, idioma);
        Usuario u = usuarioDAO.buscarPorId(idUsuario);
        if (u == null) {
            throw new NegocioException("El usuario no existe.");
        }
        Perfil p = new Perfil();

        p.setNombre(nombre.trim());
        p.setAvatar(avatar == null ? "" : avatar.trim());
        p.setIdioma(idioma.trim());
        p.setInfantil(infantil);
        p.setUsuario(u);
        
        p.setPreferencias(new PreferenciasPerfil(idioma.trim(), "Sin definir"));
        return perfilDAO.crear(p);
    }

    @Override
    public Perfil editarPerfil(int idPerfil, String nombre, String avatar, String idioma, boolean infantil) {
        Perfil p = perfilDAO.buscarPorId(idPerfil);
        if (p == null) {
            throw new NegocioException("El perfil no existe.");
        }
        validarDatos(nombre, idioma);
        p.setNombre(nombre.trim());
        p.setAvatar(avatar == null ? "" : avatar.trim());
        p.setIdioma(idioma.trim());
        p.setInfantil(infantil);
        return perfilDAO.actualizar(p);
    }

    @Override
    public void eliminarPerfil(int idPerfil) {
        if (perfilDAO.buscarPorId(idPerfil) == null) {
            throw new NegocioException("El perfil no existe.");
        }
        perfilDAO.eliminar(idPerfil);
    }

    private void validarDatos(String nombre, String idioma) {
        if (nombre == null || nombre.trim().isEmpty() || idioma == null || idioma.trim().isEmpty()) {
            throw new NegocioException("Datos inválidos o incompletos: escribe el nombre y elige un idioma.");
        }
        if (nombre.trim().length() > 40) {
            throw new NegocioException("El nombre del perfil no puede tener más de 40 caracteres.");
        }
    }
}
