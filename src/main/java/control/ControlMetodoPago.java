/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.MetodoPago;
import entidades.Usuario;
import interfaces.IMetodoPago;
import java.util.List;
import persistencia.MetodoPagoDAO;
import persistencia.PagoDAO;
import persistencia.UsuarioDAO;

/**
 *
 * @author urias
 */
public class ControlMetodoPago implements IMetodoPago {

    public static final String[] TIPOS = {"Tarjeta de crédito", "Tarjeta de débito", "PayPal"};

    private final MetodoPagoDAO metodoDAO = new MetodoPagoDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final PagoDAO pagoDAO = new PagoDAO();

    @Override
    public List<MetodoPago> consultarMetodos(int idUsuario) {
        return metodoDAO.listarPorUsuario(idUsuario);
    }

    @Override
    public MetodoPago agregarMetodo(int idUsuario, String tipo, String referencia) {
        Usuario u = usuarioDAO.buscarPorId(idUsuario);
        if (u == null) {
            throw new NegocioException("El usuario no existe.");
        }
        MetodoPago m = new MetodoPago(tipo, enmascarar(tipo, referencia));
        m.setUsuario(u);
        return metodoDAO.crear(m);
    }

    @Override
    public MetodoPago actualizarMetodo(int idMetodo, String tipo, String referencia) {
        MetodoPago m = metodoDAO.buscarPorId(idMetodo);
        if (m == null) {
            throw new NegocioException("El método de pago no existe.");
        }
        m.setTipo(tipo);
        m.setReferenciaEnmascarada(enmascarar(tipo, referencia));
        return metodoDAO.actualizar(m);
    }

    @Override
    public void eliminarMetodo(int idMetodo) {
        if (metodoDAO.buscarPorId(idMetodo) == null) {
            throw new NegocioException("El método de pago no existe.");
        }
        if (pagoDAO.contarPorMetodo(idMetodo) > 0) {
            throw new NegocioException("No se puede eliminar: este método ya tiene pagos registrados.");
        }
        metodoDAO.eliminar(idMetodo);
    }

    private String enmascarar(String tipo, String referencia) {
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new NegocioException("Método inválido: elige el tipo de método de pago.");
        }
        if (referencia == null || referencia.trim().isEmpty()) {
            throw new NegocioException("Método inválido: escribe el número de tarjeta o el correo de PayPal.");
        }
        String ref = referencia.trim();
        if (tipo.startsWith("Tarjeta")) {
            String digitos = ref.replaceAll("[\\s-]", "");
            if (!digitos.matches("\\d{13,19}")) {
                throw new NegocioException("Método inválido: el número de tarjeta debe tener entre 13 y 19 dígitos.");
            }
            return "**** **** **** " + digitos.substring(digitos.length() - 4);
        }
        int arroba = ref.indexOf('@');
        if (arroba < 1 || !ref.substring(arroba).contains(".")) {
            throw new NegocioException("Método inválido: el correo de PayPal no es válido.");
        }
        return ref.charAt(0) + "***" + ref.substring(arroba);
    }
}
