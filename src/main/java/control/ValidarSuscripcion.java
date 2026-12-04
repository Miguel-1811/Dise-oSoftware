/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Suscripcion;
import java.util.Date;
import persistencia.SuscripcionDAO;

/**
 *
 * @author urias
 */
public class ValidarSuscripcion {

    private final SuscripcionDAO suscripcionDAO = new SuscripcionDAO();

    
    public String validarEstado(int idUsuario) {
        Suscripcion s = suscripcionDAO.buscarUltimaPorUsuario(idUsuario);
        if (s == null) {
            return "Sin suscripción";
        }
        
        if ("Activa".equals(s.getEstado()) && s.getFechaFin() != null && s.getFechaFin().before(inicioDeHoy())) {
            s.setEstado("Vencida");
            suscripcionDAO.actualizar(s);
        }
        return s.getEstado();
    }

    public boolean validarSuscripcion(int idUsuario) {
        return "Activa".equals(validarEstado(idUsuario));
    }

    
    public static Date inicioDeHoy() {
        java.util.Calendar c = java.util.Calendar.getInstance();
        c.set(java.util.Calendar.HOUR_OF_DAY, 0);
        c.set(java.util.Calendar.MINUTE, 0);
        c.set(java.util.Calendar.SECOND, 0);
        c.set(java.util.Calendar.MILLISECOND, 0);
        return c.getTime();
    }
}
