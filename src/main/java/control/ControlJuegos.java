/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Juego;
import interfaces.IJuegos;
import java.util.List;
import persistencia.JuegoDAO;
import persistencia.UsuarioDAO;

/**
 *
 * @author urias
 */
public class ControlJuegos implements IJuegos {

    private final JuegoDAO juegoDAO = new JuegoDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final ValidarSuscripcion validador = new ValidarSuscripcion();

    @Override
    public Juego obtenerJuego(int idJuego) {
        Juego j = juegoDAO.buscarPorId(idJuego);
        if (j == null) {
            throw new NegocioException("El juego no existe.");
        }
        return j;
    }

    @Override
    public Juego jugar(int idUsuario, int idJuego) {
        Juego j = obtenerJuego(idJuego);
        if (!validador.validarSuscripcion(idUsuario)) {
            throw new NegocioException("Necesitas una suscripción activa para jugar. Estado actual: "
                    + validador.validarEstado(idUsuario) + ".");
        }
        usuarioDAO.registrarJuegoJugado(idUsuario, idJuego);
        return j;
    }

    @Override
    public List<Juego> obtenerHistorial(int idUsuario) {
        return usuarioDAO.listarJuegosJugados(idUsuario);
    }

}
