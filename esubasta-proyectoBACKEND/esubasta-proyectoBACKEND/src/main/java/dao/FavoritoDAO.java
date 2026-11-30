package dao;

import jakarta.persistence.EntityManager;
import modelo.Favorito;
import util.HibernateUtil;

import java.util.List;

public class FavoritoDAO {
    public Favorito buscar(int idUsuario, int idArticulo) {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            return em.createQuery("SELECT f FROM Favorito f WHERE f.usuario.id_usuario = :usuario AND f.articulo.id_articulo = :articulo", Favorito.class)
                    .setParameter("usuario", idUsuario)
                    .setParameter("articulo", idArticulo)
                    .getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

    public List<Favorito> listarPorUsuario(int idUsuario) {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            return em.createQuery("SELECT f FROM Favorito f JOIN FETCH f.usuario JOIN FETCH f.articulo WHERE f.usuario.id_usuario = :usuario ORDER BY f.id_favorito DESC", Favorito.class)
                    .setParameter("usuario", idUsuario)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public Favorito guardar(Favorito favorito) {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(favorito);
            em.getTransaction().commit();
            return favorito;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public boolean eliminar(int idFavorito) {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Favorito favorito = em.find(Favorito.class, idFavorito);
            if (favorito == null) {
                em.getTransaction().rollback();
                return false;
            }
            em.remove(favorito);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
