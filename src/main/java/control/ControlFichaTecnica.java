/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.ContenidoMultimedia;
import interfaces.IFichaTecnica;
import persistencia.ContenidoDAO;

/**
 *
 * @author urias
 */
public class ControlFichaTecnica implements IFichaTecnica {

    private final ContenidoDAO contenidoDAO = new ContenidoDAO();

    @Override
    public ContenidoMultimedia obtenerDetalles(int idContenido) {
        ContenidoMultimedia c = contenidoDAO.buscarPorId(idContenido);
        if (c == null) {
            throw new NegocioException("El contenido seleccionado no es válido.");
        }
        return c;
    }
}
