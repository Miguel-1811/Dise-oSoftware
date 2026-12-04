/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Cancion;
import interfaces.ICatalogoMusical;
import java.util.List;
import persistencia.CancionDAO;

/**
 *
 * @author urias
 */
public class ControlCatalogoMusical implements ICatalogoMusical {

    private final CancionDAO cancionDAO = new CancionDAO();

    @Override
    public List<Cancion> explorarCatalogo() {
        return cancionDAO.listar();
    }

    @Override
    public List<Cancion> buscarMusica(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return explorarCatalogo();
        }
        return cancionDAO.buscar(texto);
    }

    @Override
    public List<Cancion> filtrarMusica(String genero, String artista) {
        return cancionDAO.filtrar(genero, artista);
    }

    @Override
    public Cancion consultarInfo(int idCancion) {
        Cancion c = cancionDAO.buscarPorId(idCancion);
        if (c == null || c.getArtista() == null) {
            throw new NegocioException("Información incompleta o inexistente para esta canción.");
        }
        return c;
    }

    @Override
    public List<String> listarGeneros() {
        return cancionDAO.listarGeneros();
    }
}
