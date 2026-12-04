/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Comentario;
import entidades.Juego;
import entidades.Usuario;
import interfaces.IResenas;
import java.util.Date;
import java.util.List;
import persistencia.ComentarioDAO;
import persistencia.JuegoDAO;
import persistencia.UsuarioDAO;

/**
 *
 * @author urias
 */
public class ControlResenas implements IResenas {

    private final ComentarioDAO comentarioDAO = new ComentarioDAO();
    private final JuegoDAO juegoDAO = new JuegoDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    public Comentario enviarResena(int idUsuario, int idJuego, String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new NegocioException("Escribe tu reseña antes de enviarla.");
        }
        if (texto.trim().length() > 500) {
            throw new NegocioException("La reseña no puede tener más de 500 caracteres.");
        }
        Usuario u = usuarioDAO.buscarPorId(idUsuario);
        Juego j = juegoDAO.buscarPorId(idJuego);
        if (u == null || j == null) {
            throw new NegocioException("Usuario o juego inexistente.");
        }
        Comentario c = new Comentario(texto.trim(), new Date());
        c.setUsuario(u);
        c.setJuego(j);
        return comentarioDAO.crear(c);
    }

    @Override
    public List<Comentario> consultarResenas(int idJuego) {
        return comentarioDAO.listarPorJuego(idJuego);
    }
}
