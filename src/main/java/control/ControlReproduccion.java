/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.ContenidoMultimedia;
import interfaces.IReproduccion;
import persistencia.ContenidoDAO;

/**
 *
 * @author urias
 */
public class ControlReproduccion implements IReproduccion {

    private final ContenidoDAO contenidoDAO = new ContenidoDAO();

    @Override
    public String iniciarStream(int idContenido) {
        ContenidoMultimedia c = contenidoDAO.buscarPorId(idContenido);
        if (c == null || !c.isDisponible()) {
            throw new NegocioException("El contenido no está disponible por el momento.");
        }
        if (c.getUrlVideo() == null || c.getUrlVideo().trim().isEmpty()) {
            throw new NegocioException("El contenido no tiene un video asociado.");
        }
        return c.getUrlVideo();
    }
}
