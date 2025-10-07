package vallegrade.edu.pe.controller;

import vallegrade.edu.pe.model.Producto;
import vallegrade.edu.pe.model.ProductoDAO;
import vallegrade.edu.pe.view.FrmProducto;

import javax.swing.*;
import java.awt.event.*;
import java.util.List;

public class ProductoController implements ActionListener {

    private FrmProducto vista;
    private ProductoDAO dao;

    public ProductoController(FrmProducto vista) {
        this.vista = vista;
        this.dao = new ProductoDAO();

        // Eventos de botones
        this.vista.btnAgregar.addActionListener(this);
        this.vista.btnActualizar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.btnLimpiar.addActionListener(this);

        // Cargar lista al iniciar
        listarProductos();
    }

    // Manejar eventos de botones
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnAgregar) {
            agregarProducto();
        } else if (e.getSource() == vista.btnActualizar) {
            actualizarProducto();
        } else if (e.getSource() == vista.btnEliminar) {
            eliminarProducto();
        } else if (e.getSource() == vista.btnLimpiar) {
            vista.limpiarCampos();
        }
    }

    // === Listar productos ===
    private void listarProductos() {
        List<Producto> lista = dao.listar();
        vista.mostrarProductos(lista);
    }

    // === Agregar producto ===
    private void agregarProducto() {
        try {
            Producto p = vista.obtenerDatosFormulario();
            if (dao.agregar(p)) {
                JOptionPane.showMessageDialog(vista, "Producto agregado correctamente");
                listarProductos();
                vista.limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(vista, "Error al agregar producto");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Datos inválidos: " + ex.getMessage());
        }
    }

    // === Actualizar producto ===
    private void actualizarProducto() {
        try {
            Producto p = vista.obtenerDatosFormulario();
            if (dao.actualizar(p)) {
                JOptionPane.showMessageDialog(vista, "Producto actualizado correctamente");
                listarProductos();
                vista.limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(vista, "Error al actualizar producto");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Datos inválidos: " + ex.getMessage());
        }
    }

    // === Eliminar producto ===
    private void eliminarProducto() {
        int fila = vista.tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un producto primero");
            return;
        }

        int id = Integer.parseInt(vista.tabla.getValueAt(fila, 0).toString());
        int confirm = JOptionPane.showConfirmDialog(vista, "¿Seguro que desea eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try (var con = vallegrade.edu.pe.database.ConexionBD.getConexion();
                 var ps = con.prepareStatement("DELETE FROM producto WHERE id = ?")) {

                ps.setInt(1, id);
                if (ps.executeUpdate() > 0) {
                    JOptionPane.showMessageDialog(vista, "Producto eliminado correctamente");
                    listarProductos();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(vista, "Error al eliminar: " + ex.getMessage());
            }
        }
    }
}
