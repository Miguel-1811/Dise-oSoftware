/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Comentario;
import java.util.List;

/**
 *
 * @author urias
 */
public interface IResenas {

    Comentario enviarResena(int idUsuario, int idJuego, String texto);

    List<Comentario> consultarResenas(int idJuego);
}
