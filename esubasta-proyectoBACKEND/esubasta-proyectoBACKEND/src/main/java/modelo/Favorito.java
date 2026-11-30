package modelo;
import jakarta.persistence.*;
@Entity @Table(name = "favoritos")
public class Favorito {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_favorito;
    @ManyToOne @JoinColumn(name = "id_usuario") private Usuario usuario;
    @ManyToOne @JoinColumn(name = "id_articulo") private Articulo articulo;
    public Favorito() {}
    public int getId_favorito() { return id_favorito; }
    public void setId_favorito(int id_favorito) { this.id_favorito = id_favorito; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public Articulo getArticulo() { return articulo; }
    public void setArticulo(Articulo articulo) { this.articulo = articulo; }
}
