/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Plan;
import entidades.Suscripcion;
import java.util.List;

/**
 *
 * @author urias
 */
public interface ISuscripcion {

    List<Plan> consultarPlanes();

    Suscripcion consultarSuscripcion(int idUsuario);

    Suscripcion administrarPlan(int idUsuario, int idPlan);

    Suscripcion cancelarSuscripcion(int idUsuario);

    Suscripcion reactivarSuscripcion(int idUsuario);

    String validarEstado(int idUsuario);
}
