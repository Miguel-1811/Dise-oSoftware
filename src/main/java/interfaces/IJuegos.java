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
public interface IJuegos {

    Juego obtenerJuego(int idJuego);

    Juego jugar(int idUsuario, int idJuego);

    List<Juego> obtenerHistorial(int idUsuario);
}
