/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Juego;
import interfaces.ICatalogoJuegos;
import java.util.List;
import persistencia.JuegoDAO;

/**
 *
 * @author urias
 */
public class ControlCatalogoJuegos implements ICatalogoJuegos {

    private final JuegoDAO juegoDAO = new JuegoDAO();

    @Override
    public List<Juego> obtenerCatalogo() {
        return juegoDAO.listar();
    }

    @Override
    public List<String> obtenerGeneros() {
        return juegoDAO.listarGeneros();
    }
}
