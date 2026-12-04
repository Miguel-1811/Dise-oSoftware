/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Cancion;
import java.util.List;

/**
 *
 * @author urias
 */
public interface ICatalogoMusical {

    List<Cancion> explorarCatalogo();

    List<Cancion> buscarMusica(String texto);

    List<Cancion> filtrarMusica(String genero, String artista);

    Cancion consultarInfo(int idCancion);

    List<String> listarGeneros();
}
