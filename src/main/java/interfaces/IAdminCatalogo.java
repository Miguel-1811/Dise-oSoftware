/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.ContenidoMultimedia;
import java.util.List;

/**
 *
 * @author urias
 */
public interface IAdminCatalogo {

    List<ContenidoMultimedia> listarContenido();

    ContenidoMultimedia registrarContenido(String titulo, String categoria, String descripcion,
            String urlVideo, boolean disponible);

    ContenidoMultimedia actualizarContenido(int idContenido, String titulo, String categoria,
            String descripcion, String urlVideo, boolean disponible);

    void eliminarContenido(int idContenido);
}
