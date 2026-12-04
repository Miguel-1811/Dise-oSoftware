/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Pago;
import java.util.Date;
import java.util.List;

/**
 *
 * @author urias
 */
public interface IHistorialPagos {

    List<Pago> consultarHistorial(int idUsuario);

    List<Pago> filtrarPorFecha(int idUsuario, Date desde, Date hasta);
}
