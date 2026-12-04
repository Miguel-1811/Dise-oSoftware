/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Cancion;
import entidades.ConfiguracionReproductor;
import java.util.List;

/**
 *
 * @author urias
 */
public interface IReproductorMusical {

    void cargarCola(List<Cancion> canciones);

    Cancion reproducir(int idCancion);

    void pausar();

    Cancion siguiente();

    Cancion getCancionActual();

    boolean isReproduciendo();

    ConfiguracionReproductor consultarConfiguracion(int idUsuario);

    ConfiguracionReproductor configurar(int idUsuario, int volumen, String modoReproduccion);
}
