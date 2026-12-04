/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;
import entidades.Perfil;
import java.util.List;
/**
 *
 * @author urias
 */
public interface IPerfiles {

    List<Perfil> consultarPerfiles(int idUsuario);

    Perfil agregarPerfil(int idUsuario, String nombre, String avatar, String idioma, boolean infantil);

    Perfil editarPerfil(int idPerfil, String nombre, String avatar, String idioma, boolean infantil);

    void eliminarPerfil(int idPerfil);
}
