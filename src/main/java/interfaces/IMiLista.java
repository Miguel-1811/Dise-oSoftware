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
public interface IMiLista {

    boolean actualizarLista(int idUsuario, int idContenido);

    boolean estaEnLista(int idUsuario, int idContenido);

    List<ContenidoMultimedia> consultarLista(int idUsuario);
}
