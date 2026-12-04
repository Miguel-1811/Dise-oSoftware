/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Cancion;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *
 * @author urias
 */
public class ReproductorMusical {

    private final List<Cancion> cola = new ArrayList<>();
    private final Random azar = new Random();
    private Cancion actual;
    private boolean reproduciendo;
    private String modo = "Normal";

    public void cargarCola(List<Cancion> canciones) {
        cola.clear();
        cola.addAll(canciones);
    }

    public void reproducir(Cancion c) {
        actual = c;
        reproduciendo = true;
    }

    public void pausar() {
        reproduciendo = false;
    }

    public Cancion siguiente() {
        if (cola.isEmpty()) {
            throw new NegocioException("No hay canciones en la cola. Busca o filtra canciones primero.");
        }
        Cancion proxima;
        int pos = actual == null ? -1 : cola.indexOf(actual);
        if ("Repetir".equals(modo) && actual != null) {
            proxima = actual;
        } else if ("Aleatorio".equals(modo)) {
            proxima = cola.get(azar.nextInt(cola.size()));
        } else {
            if (pos + 1 >= cola.size()) {
                throw new NegocioException("No hay más canciones en la cola.");
            }
            proxima = cola.get(pos + 1);
        }
        reproducir(proxima);
        return proxima;
    }

    public Cancion getActual() {
        return actual;
    }

    public boolean isReproduciendo() {
        return reproduciendo;
    }

    public void setModo(String modo) {
        this.modo = modo;
    }
}
