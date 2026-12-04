/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Juego;
import java.util.List;

/**
 *
 * @author urias
 */
public interface ICatalogoJuegos {

    List<Juego> obtenerCatalogo();

    List<String> obtenerGeneros();
}
