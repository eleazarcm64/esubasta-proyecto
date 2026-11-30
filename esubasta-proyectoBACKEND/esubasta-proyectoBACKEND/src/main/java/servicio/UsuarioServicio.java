package servicio;

import dao.UsuarioDAO;
import modelo.Usuario;
import java.util.List;

public class UsuarioServicio {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public Usuario registrar(Usuario usuario) {
        if (usuario.getNombre() == null || usuario.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new IllegalArgumentException("El correo es obligatorio.");
        }
        if (usuarioDAO.buscarPorEmail(usuario.getEmail()) != null) {
            throw new IllegalArgumentException("El correo ya está registrado.");
        }
        if (usuario.getTipo() == null || usuario.getTipo().isBlank()) {
            usuario.setTipo("comprador");
        }
        return usuarioDAO.guardar(usuario);
    }

    public Usuario login(String email, String password) {
        Usuario u = usuarioDAO.buscarPorEmail(email);
        if (u == null || !u.getPassword().equals(password)) {
            throw new IllegalArgumentException("Credenciales incorrectas.");
        }
        return u;
    }

    public List<Usuario> listarTodos() {
        return usuarioDAO.listarTodos();
    }

    public Usuario actualizar(int id, String passwordActual, String nombre, String email,
                             String tipo, String passwordNueva) {
        Usuario usuario = usuarioDAO.buscarPorId(id);
        if (usuario == null) throw new IllegalArgumentException("Usuario no encontrado.");
        if (passwordActual == null || !passwordActual.equals(usuario.getPassword())) {
            throw new IllegalArgumentException("La contraseña actual es incorrecta.");
        }
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre es obligatorio.");
        if (email == null || email.isBlank()) throw new IllegalArgumentException("El correo es obligatorio.");
        if (!List.of("comprador", "vendedor", "ambos").contains(tipo == null ? "" : tipo.toLowerCase())) {
            throw new IllegalArgumentException("El tipo debe ser comprador, vendedor o ambos.");
        }
        Usuario otro = usuarioDAO.buscarPorEmail(email);
        if (otro != null && otro.getId_usuario() != id) {
            throw new IllegalArgumentException("El correo ya está registrado por otro usuario.");
        }

        usuario.setNombre(nombre.trim());
        usuario.setEmail(email.trim());
        usuario.setTipo(tipo.toLowerCase());
        if (passwordNueva != null && !passwordNueva.isBlank()) usuario.setPassword(passwordNueva);
        return usuarioDAO.actualizar(usuario);
    }
}
