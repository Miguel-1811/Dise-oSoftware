/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.ContenidoMultimedia;
import entidades.MiLista;
import entidades.Usuario;
import interfaces.IMiLista;
import java.util.Date;
import java.util.List;
import persistencia.ContenidoDAO;
import persistencia.MiListaDAO;
import persistencia.UsuarioDAO;

/**
 *
 * @author urias
 */
public class ControlMiLista implements IMiLista {

    private final MiListaDAO miListaDAO = new MiListaDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final ContenidoDAO contenidoDAO = new ContenidoDAO();

    @Override
    public boolean actualizarLista(int idUsuario, int idContenido) {
        MiLista existente = miListaDAO.buscar(idUsuario, idContenido);
        if (existente != null) {
            miListaDAO.eliminar(existente.getIdMiLista());
            return false;
        }
        Usuario u = usuarioDAO.buscarPorId(idUsuario);
        ContenidoMultimedia c = contenidoDAO.buscarPorId(idContenido);
        if (u == null || c == null) {
            throw new NegocioException("Usuario o contenido inexistente.");
        }
        MiLista nuevo = new MiLista(new Date());
        nuevo.setUsuario(u);
        nuevo.setContenido(c);
        miListaDAO.crear(nuevo);
        return true;
    }

    @Override
    public boolean estaEnLista(int idUsuario, int idContenido) {
        return miListaDAO.buscar(idUsuario, idContenido) != null;
    }

    @Override
    public List<ContenidoMultimedia> consultarLista(int idUsuario) {
        return miListaDAO.listarContenidoPorUsuario(idUsuario);
    }
}
