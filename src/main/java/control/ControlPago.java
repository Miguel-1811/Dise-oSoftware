/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.MetodoPago;
import entidades.Pago;
import entidades.Suscripcion;
import interfaces.IPago;
import java.util.Calendar;
import java.util.Date;
import persistencia.MetodoPagoDAO;
import persistencia.PagoDAO;
import persistencia.SuscripcionDAO;

/**
 *
 * @author urias
 */
public class ControlPago implements IPago {

    private final SuscripcionDAO suscripcionDAO = new SuscripcionDAO();
    private final MetodoPagoDAO metodoDAO = new MetodoPagoDAO();
    private final PagoDAO pagoDAO = new PagoDAO();

    @Override
    public Pago realizarPago(int idUsuario, int idMetodo) {
        Suscripcion s = suscripcionDAO.buscarUltimaPorUsuario(idUsuario);
        if (s == null || s.getPlan() == null) {
            throw new NegocioException("Primero elige un plan de suscripción.");
        }
        if ("Cancelada".equals(s.getEstado())) {
            throw new NegocioException("Tu suscripción está cancelada. Elige un plan para contratar de nuevo.");
        }
        if (!validarPago(idUsuario, idMetodo)) {
            throw new NegocioException("Método de pago inválido.");
        }
        MetodoPago m = metodoDAO.buscarPorId(idMetodo);
        if (m.getReferenciaEnmascarada().endsWith("0000")) {
            registrarPago(s.getIdSuscripcion(), idMetodo, "Rechazado");
            throw new NegocioException("Pago rechazado por el banco. Intenta con otro método.");
        }
        Pago pago = registrarPago(s.getIdSuscripcion(), idMetodo, "Aprobado");
        activar(s);
        return pago;
    }

    @Override
    public boolean validarPago(int idUsuario, int idMetodo) {
        MetodoPago m = metodoDAO.buscarPorId(idMetodo);
        return m != null && m.getUsuario().getIdUsuario() == idUsuario
                && m.getReferenciaEnmascarada() != null && !m.getReferenciaEnmascarada().isEmpty();
    }

    @Override
    public Pago registrarPago(int idSuscripcion, int idMetodo, String estado) {
        Suscripcion s = suscripcionDAO.buscarPorId(idSuscripcion);
        MetodoPago m = metodoDAO.buscarPorId(idMetodo);
        if (s == null || m == null) {
            throw new NegocioException("No se pudo registrar el pago: suscripción o método inexistente.");
        }
        Pago p = new Pago(new Date(), s.getPlan().getPrecio(), estado);
        p.setSuscripcion(s);
        p.setMetodoPago(m);
        return pagoDAO.crear(p);
    }

    private void activar(Suscripcion s) {
        Calendar c = Calendar.getInstance();
        Date inicio = c.getTime();
        c.add(Calendar.MONTH, s.getPlan().getDuracion());
        s.setFechaInicio(inicio);
        s.setFechaFin(c.getTime());
        s.setEstado("Activa");
        suscripcionDAO.actualizar(s);
    }
}
