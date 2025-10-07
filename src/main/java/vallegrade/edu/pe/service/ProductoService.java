package vallegrade.edu.pe.service;

import vallegrade.edu.pe.model.Producto;
import vallegrade.edu.pe.model.ProductoDAO;
import java.util.List;

public class ProductoService {
    private ProductoDAO dao = new ProductoDAO();

    public List<Producto> obtenerProductos() {
        return dao.listar();
    }

    public boolean agregarProducto(Producto producto) {
        boolean dato = false; // ✅ inicialización
        if (producto != null) {
            dato = dao.agregar(producto);
        }
        return dato;
    }

    public boolean actualizarProducto(Producto producto) {
        boolean dato = false; // ✅ inicialización
        if (producto != null) {
            dato = dao.actualizar(producto);
        }
        return dato;
    }
}
