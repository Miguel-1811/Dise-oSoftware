/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.ContenidoMultimedia;
import interfaces.ICatalogoStreaming;
import java.util.List;
import persistencia.ContenidoDAO;

/**
 *
 * @author urias
 */
public class ControlCatalogoStreaming implements ICatalogoStreaming {

    public static final String TODAS = "Todas";

    private final ContenidoDAO contenidoDAO = new ContenidoDAO();

    @Override
    public List<ContenidoMultimedia> aplicarFiltro(String categoria) {
        if (categoria == null || categoria.trim().isEmpty() || TODAS.equals(categoria)) {
            return contenidoDAO.listarDisponibles();
        }
        return contenidoDAO.listarPorCategoria(categoria);
    }

    @Override
    public List<String> obtenerCategorias() {
        return contenidoDAO.listarCategorias();
    }

}
