/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Pago;

/**
 *
 * @author urias
 */
public interface IPago {

    Pago realizarPago(int idUsuario, int idMetodo);

    boolean validarPago(int idUsuario, int idMetodo);

    Pago registrarPago(int idSuscripcion, int idMetodo, String estado);
}
