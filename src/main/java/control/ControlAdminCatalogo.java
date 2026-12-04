/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.ContenidoMultimedia;
import interfaces.IAdminCatalogo;
import java.util.List;
import persistencia.ContenidoDAO;
import persistencia.MiListaDAO;

/**
 *
 * @author urias
 */
public class ControlAdminCatalogo implements IAdminCatalogo {

    private final ContenidoDAO contenidoDAO = new ContenidoDAO();
    private final MiListaDAO miListaDAO = new MiListaDAO();

    @Override
    public List<ContenidoMultimedia> listarContenido() {
        return contenidoDAO.listar();
    }

    @Override
    public ContenidoMultimedia registrarContenido(String titulo, String categoria, String descripcion,
            String urlVideo, boolean disponible) {
        validar(titulo, categoria);
        return contenidoDAO.crear(new ContenidoMultimedia(titulo.trim(), categoria.trim(),
                texto(descripcion), texto(urlVideo), disponible));
    }

    @Override
    public ContenidoMultimedia actualizarContenido(int idContenido, String titulo, String categoria,
            String descripcion, String urlVideo, boolean disponible) {
        ContenidoMultimedia c = contenidoDAO.buscarPorId(idContenido);
        if (c == null) {
            throw new NegocioException("El contenido no existe.");
        }
        validar(titulo, categoria);
        c.setTitulo(titulo.trim());
        c.setCategoria(categoria.trim());
        c.setDescripcion(texto(descripcion));
        c.setUrlVideo(texto(urlVideo));
        c.setDisponible(disponible);
        return contenidoDAO.actualizar(c);
    }

    @Override
    public void eliminarContenido(int idContenido) {
        if (contenidoDAO.buscarPorId(idContenido) == null) {
            throw new NegocioException("El contenido no existe.");
        }
        miListaDAO.eliminarPorContenido(idContenido);
        contenidoDAO.eliminar(idContenido);
    }

    private void validar(String titulo, String categoria) {
        if (titulo == null || titulo.trim().isEmpty() || categoria == null || categoria.trim().isEmpty()) {
            throw new NegocioException("El título y la categoría son obligatorios.");
        }
    }

    private String texto(String s) {
        return s == null ? "" : s.trim();
    }
}
