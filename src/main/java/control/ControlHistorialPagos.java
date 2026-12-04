/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Pago;
import interfaces.IHistorialPagos;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import persistencia.PagoDAO;

/**
 *
 * @author urias
 */
public class ControlHistorialPagos implements IHistorialPagos {

    private final PagoDAO pagoDAO = new PagoDAO();

    @Override
    public List<Pago> consultarHistorial(int idUsuario) {
        return pagoDAO.listarPorUsuario(idUsuario);
    }

    @Override
    public List<Pago> filtrarPorFecha(int idUsuario, Date desde, Date hasta) {
        if (desde == null || hasta == null) {
            throw new NegocioException("Indica la fecha inicial y la fecha final.");
        }
        if (desde.after(hasta)) {
            throw new NegocioException("La fecha inicial no puede ser posterior a la final.");
        }

        Calendar c = Calendar.getInstance();
        c.setTime(hasta);
        c.add(Calendar.DAY_OF_MONTH, 1);
        return pagoDAO.listarPorUsuarioYFechas(idUsuario, desde, c.getTime());
    }
}
