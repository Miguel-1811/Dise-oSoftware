/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.MetodoPago;
import java.util.List;

/**
 *
 * @author urias
 */
public interface IMetodoPago {

    List<MetodoPago> consultarMetodos(int idUsuario);

    MetodoPago agregarMetodo(int idUsuario, String tipo, String referencia);

    MetodoPago actualizarMetodo(int idMetodo, String tipo, String referencia);

    void eliminarMetodo(int idMetodo);
}
