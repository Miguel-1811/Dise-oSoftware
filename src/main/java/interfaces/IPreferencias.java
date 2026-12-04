/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.PreferenciasPerfil;

/**
 *
 * @author urias
 */
public interface IPreferencias {

    PreferenciasPerfil consultarPreferencias(int idPerfil);

    PreferenciasPerfil actualizarPreferencias(int idPerfil, String idioma, String generoPreferido);

}
