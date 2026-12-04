/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Plan;
import entidades.Suscripcion;
import entidades.Usuario;
import interfaces.ISuscripcion;
import java.util.List;
import persistencia.PlanDAO;
import persistencia.SuscripcionDAO;
import persistencia.UsuarioDAO;

/**
 *
 * @author urias
 */
public class ControlSuscripcion implements ISuscripcion {

    private final SuscripcionDAO suscripcionDAO = new SuscripcionDAO();
    private final PlanDAO planDAO = new PlanDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final ValidarSuscripcion validador = new ValidarSuscripcion();

    @Override
    public List<Plan> consultarPlanes() {
        return planDAO.listarOrdenados();
    }

    @Override
    public Suscripcion consultarSuscripcion(int idUsuario) {
        validador.validarEstado(idUsuario);
        return suscripcionDAO.buscarUltimaPorUsuario(idUsuario);
    }

    @Override
    public Suscripcion administrarPlan(int idUsuario, int idPlan) {
        Plan plan = planDAO.buscarPorId(idPlan);
        if (plan == null) {
            throw new NegocioException("El plan no está disponible.");
        }
        Usuario u = usuarioDAO.buscarPorId(idUsuario);
        if (u == null) {
            throw new NegocioException("El usuario no existe.");
        }
        Suscripcion s = consultarSuscripcion(idUsuario);
        if (s == null || "Cancelada".equals(s.getEstado()) || "Vencida".equals(s.getEstado())) {
            Suscripcion nueva = new Suscripcion();
            nueva.setUsuario(u);
            nueva.setPlan(plan);
            nueva.setEstado("Pendiente");
            return suscripcionDAO.crear(nueva);
        }
        s.setPlan(plan);
        return suscripcionDAO.actualizar(s);
    }

    @Override
    public Suscripcion cancelarSuscripcion(int idUsuario) {
        Suscripcion s = consultarSuscripcion(idUsuario);
        if (s == null || "Cancelada".equals(s.getEstado())) {
            throw new NegocioException("No hay una suscripción para cancelar (inexistente o ya cancelada).");
        }
        s.setEstado("Cancelada");
        return suscripcionDAO.actualizar(s);
    }

    @Override
    public Suscripcion reactivarSuscripcion(int idUsuario) {
        Suscripcion s = consultarSuscripcion(idUsuario);
        if (s == null || !"Cancelada".equals(s.getEstado())) {
            throw new NegocioException("Reactivación no permitida: solo se puede reactivar una suscripción cancelada.");
        }
        if (s.getFechaFin() == null || s.getFechaFin().before(ValidarSuscripcion.inicioDeHoy())) {
            throw new NegocioException("Reactivación no permitida: la suscripción ya terminó. Elige un plan y realiza un nuevo pago.");
        }
        s.setEstado("Activa");
        return suscripcionDAO.actualizar(s);
    }

    @Override
    public String validarEstado(int idUsuario) {
        return validador.validarEstado(idUsuario);
    }
}
