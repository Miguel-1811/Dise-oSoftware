/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import interfaces.IPreferencias;
import entidades.Perfil;
import entidades.PreferenciasPerfil;
import interfaces.IPreferencias;
import persistencia.PerfilDAO;
import persistencia.PreferenciasPerfilDAO;
/**
 *
 * @author urias
 */
public class ControlPreferencias implements IPreferencias{
    private final PerfilDAO perfilDAO = new PerfilDAO();
    private final PreferenciasPerfilDAO preferenciasDAO = new PreferenciasPerfilDAO();

    @Override
    public PreferenciasPerfil consultarPreferencias(int idPerfil) {
        Perfil p = perfilDAO.buscarPorId(idPerfil);
        if (p == null) {
            throw new NegocioException("El perfil no existe.");
        }
        if (p.getPreferencias() == null) {
            p.setPreferencias(new PreferenciasPerfil(p.getIdioma(), "Sin definir"));
            p = perfilDAO.actualizar(p);
        }
        return p.getPreferencias();
    }

    @Override
    public PreferenciasPerfil actualizarPreferencias(int idPerfil, String idioma, String generoPreferido) {
        if (idioma == null || idioma.trim().isEmpty() || generoPreferido == null || generoPreferido.trim().isEmpty()) {
            throw new NegocioException("Preferencias inválidas: elige el idioma y el género preferido.");
        }
        PreferenciasPerfil pref = consultarPreferencias(idPerfil);
        pref.setIdioma(idioma.trim());
        pref.setGeneroPreferido(generoPreferido.trim());
        return preferenciasDAO.actualizar(pref);
    }
}
