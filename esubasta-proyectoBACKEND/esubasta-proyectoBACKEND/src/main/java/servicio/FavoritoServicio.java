package servicio;

import dao.ArticuloDAO;
import dao.FavoritoDAO;
import dao.UsuarioDAO;
import modelo.Articulo;
import modelo.Favorito;
import modelo.Usuario;

import java.util.List;

public class FavoritoServicio {
    private final FavoritoDAO favoritoDAO = new FavoritoDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final ArticuloDAO articuloDAO = new ArticuloDAO();

    public List<Favorito> listarPorUsuario(int idUsuario) {
        if (usuarioDAO.buscarPorId(idUsuario) == null) throw new IllegalArgumentException("Usuario no encontrado.");
        return favoritoDAO.listarPorUsuario(idUsuario);
    }

    public Favorito agregar(int idUsuario, int idArticulo) {
        Usuario usuario = usuarioDAO.buscarPorId(idUsuario);
        if (usuario == null) throw new IllegalArgumentException("Usuario no encontrado.");
        Articulo articulo = articuloDAO.buscarPorId(idArticulo);
        if (articulo == null) throw new IllegalArgumentException("Artículo no encontrado.");
        Favorito existente = favoritoDAO.buscar(idUsuario, idArticulo);
        if (existente != null) return existente;

        Favorito favorito = new Favorito();
        favorito.setUsuario(usuario);
        favorito.setArticulo(articulo);
        return favoritoDAO.guardar(favorito);
    }

    public boolean eliminar(int idFavorito) {
        return favoritoDAO.eliminar(idFavorito);
    }
}
