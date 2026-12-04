/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Cancion;
import entidades.ConfiguracionReproductor;
import entidades.Usuario;
import interfaces.IReproductorMusical;
import java.util.Arrays;
import java.util.List;
import persistencia.CancionDAO;
import persistencia.ConfiguracionReproductorDAO;
import persistencia.UsuarioDAO;

/**
 *
 * @author urias
 */
public class ControlReproductorMusical implements IReproductorMusical {

    public static final List<String> MODOS = Arrays.asList("Normal", "Repetir", "Aleatorio");

    private final CancionDAO cancionDAO = new CancionDAO();
    private final ConfiguracionReproductorDAO configDAO = new ConfiguracionReproductorDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final ReproductorMusical reproductor = new ReproductorMusical();

    @Override
    public void cargarCola(List<Cancion> canciones) {
        reproductor.cargarCola(canciones);
    }

    @Override
    public Cancion reproducir(int idCancion) {
        Cancion c = cancionDAO.buscarPorId(idCancion);
        if (c == null) {
            throw new NegocioException("Canción no disponible.");
        }
        reproductor.reproducir(c);
        return c;
    }

    @Override
    public void pausar() {
        if (reproductor.getActual() == null) {
            throw new NegocioException("No hay ninguna canción en reproducción.");
        }
        reproductor.pausar();
    }

    @Override
    public Cancion siguiente() {
        return reproductor.siguiente();
    }

    @Override
    public Cancion getCancionActual() {
        return reproductor.getActual();
    }

    @Override
    public boolean isReproduciendo() {
        return reproductor.isReproduciendo();
    }

    @Override
    public ConfiguracionReproductor consultarConfiguracion(int idUsuario) {
        ConfiguracionReproductor c = configDAO.buscarPorUsuario(idUsuario);
        if (c != null) {
            reproductor.setModo(c.getModoReproduccion());
        }
        return c;
    }

    @Override
    public ConfiguracionReproductor configurar(int idUsuario, int volumen, String modoReproduccion) {
        if (volumen < 0 || volumen > 100 || modoReproduccion == null || !MODOS.contains(modoReproduccion)) {
            throw new NegocioException("Configuración inválida: el volumen va de 0 a 100 y el modo debe ser Normal, Repetir o Aleatorio.");
        }
        ConfiguracionReproductor c = configDAO.buscarPorUsuario(idUsuario);
        if (c == null) {
            Usuario u = usuarioDAO.buscarPorId(idUsuario);
            if (u == null) {
                throw new NegocioException("El usuario no existe.");
            }
            c = new ConfiguracionReproductor(volumen, modoReproduccion);
            c.setUsuario(u);
            c = configDAO.crear(c);
        } else {
            c.setVolumen(volumen);
            c.setModoReproduccion(modoReproduccion);
            c = configDAO.actualizar(c);
        }
        reproductor.setModo(modoReproduccion);
        return c;
    }
}
