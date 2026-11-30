# eSubasta — Frontend HTML Puro

Se agregó la carpeta `frontend/` en la raíz del proyecto (`esubasta-proyecto-basedeDatos-r/frontend/`) con páginas en **HTML puro** (CSS y JavaScript integrados sin frameworks externos) alineadas con las entidades JPA y los endpoints de `ApiServer.java` (`http://localhost:8080/api`):

- `index.html`: Listado y búsqueda de subastas activas (`GET /api/articulos/activos`, `GET /api/articulos?titulo=...`, `GET /api/categorias`).
- `articulo.html`: Detalle del artículo, historial de pujas (`GET /api/pujas?id_articulo=...`) y formulario para enviar pujas (`POST /api/pujas`).
- `publicar.html`: Formulario para publicar un nuevo artículo (`POST /api/articulos`).
- `categorias.html`: Vista para consultar y gestionar la entidad `Categoria` (`id_categoria`, `nombre`, `descripcion`).
- `favoritos.html`: Vista para la entidad `Favorito` (`id_favorito`, `usuario`, `articulo`).
- `usuarios.html`: Registro de usuarios (`POST /api/usuarios/registro`) y listado (`GET /api/usuarios`).
