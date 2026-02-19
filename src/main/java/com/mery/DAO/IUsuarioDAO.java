package com.mery.DAO;

import com.mery.models.Usuario;
import java.util.List;

/**
 * Interfaz DAO para operaciones sobre la tabla 'usuarios'.
 */
public interface IUsuarioDAO {

    /** Registra un nuevo usuario en la base de datos. */
    void registrarUsuario(Usuario usuario);

    /** Busca un usuario por su email. */
    Usuario getUsuarioByEmail(String email);

    /** Devuelve todos los usuarios. */
    List<Usuario> getUsuarios();

    /** Comprueba si un email ya existe en la BD (para Ajax). */
    boolean emailExiste(String email);

    /** Actualiza los datos del perfil (excepto email y NIF). */
    void actualizarPerfil(Usuario usuario);

    /** Actualiza la contraseña de un usuario. */
    void actualizarPassword(int idUsuario, String nuevaPassword);

    /** Actualiza la fecha de último acceso. */
    void actualizarUltimoAcceso(int idUsuario);
}
