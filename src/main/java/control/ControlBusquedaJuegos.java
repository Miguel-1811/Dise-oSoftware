/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Juego;
import interfaces.IBusquedaJuegos;
import java.util.List;
import persistencia.JuegoDAO;

/**
 *
 * @author urias
 */
public class ControlBusquedaJuegos implements IBusquedaJuegos {

    private final JuegoDAO juegoDAO = new JuegoDAO();

    @Override
    public List<Juego> buscarJuegos(String texto, String genero) {
        return juegoDAO.buscar(texto, genero);
    }
}
