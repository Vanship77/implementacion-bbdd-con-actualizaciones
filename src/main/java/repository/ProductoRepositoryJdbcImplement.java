package repository;

import models.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositoryJdbcImplement implements Repository<Producto> {

    private Connection conn;

    public ProductoRepositoryJdbcImplement(Connection conn) {
        this.conn = conn;
    }

    // ============================
    // LISTAR TODOS LOS PRODUCTOS
    // ============================
    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> productos = new ArrayList<>();

        String sql = "SELECT * FROM producto ORDER BY idproducto ASC";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                productos.add(getProducto(rs));
            }
        }

        return productos;
    }

    // ============================
    // BUSCAR POR ID
    // ============================
    @Override
    public Producto porId(Long id) throws SQLException {
        Producto p = null;

        String sql = "SELECT * FROM producto WHERE idproducto = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = getProducto(rs);
                }
            }
        }

        return p;
    }

    // ============================
    // GUARDAR (INSERTAR / ACTUALIZAR)
    // ============================
    @Override
    public void guardar(Producto p) throws SQLException {

        boolean esUpdate = p.getIdProducto() != null && p.getIdProducto() > 0;

        String sql;

        if (esUpdate) {
            sql = "UPDATE producto SET nombre=?, categoria=?, precio=?, stock=?, descripcion=?, fecha_elaboracion=?, fecha_caducidad=?, condicion=? WHERE idproducto=?";
        } else {
            sql = "INSERT INTO producto(nombre, categoria, precio, stock, descripcion, fecha_elaboracion, fecha_caducidad, condicion) VALUES(?,?,?,?,?,?,?,?)";
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCategoria());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getDescripcion());

            // Manejo de fechas (pueden ser null)
            if (p.getFechaElaboracion() != null) {
                ps.setDate(6, Date.valueOf(p.getFechaElaboracion()));
            } else {
                ps.setNull(6, Types.DATE);
            }

            if (p.getFechaCaducidad() != null) {
                ps.setDate(7, Date.valueOf(p.getFechaCaducidad()));
            } else {
                ps.setNull(7, Types.DATE);
            }

            ps.setInt(8, p.getCondicion());

            if (esUpdate) {
                ps.setLong(9, p.getIdProducto());
            }

            ps.executeUpdate();
        }
    }

    // ============================
    // ELIMINAR PRODUCTO
    // ============================
    @Override
    public void eliminar(Long id) throws SQLException {
        String sql = "DELETE FROM producto WHERE idproducto = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    // ============================
    // DESACTIVAR (condicion = 0)
    // ============================
    @Override
    public void desactivar(Long id) throws SQLException {
        String sql = "UPDATE producto SET condicion = 0 WHERE idproducto = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    // ============================
    // ACTIVAR (condicion = 1)
    // ============================
    @Override
    public void activar(Long id) throws SQLException {
        String sql = "UPDATE producto SET condicion = 1 WHERE idproducto = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    // ============================
    // MAPEO DE PRODUCTO
    // ============================
    private Producto getProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getLong("idproducto"));
        p.setNombre(rs.getString("nombre"));
        p.setCategoria(rs.getString("categoria"));
        p.setPrecio(rs.getDouble("precio"));
        p.setStock(rs.getInt("stock"));
        p.setDescripcion(rs.getString("descripcion"));

        // Manejo de fechas desde la base de datos
        Date fechaElaboracion = rs.getDate("fecha_elaboracion");
        if (fechaElaboracion != null) {
            p.setFechaElaboracion(fechaElaboracion.toLocalDate());
        }

        Date fechaCaducidad = rs.getDate("fecha_caducidad");
        if (fechaCaducidad != null) {
            p.setFechaCaducidad(fechaCaducidad.toLocalDate());
        }

        p.setCondicion(rs.getInt("condicion"));
        return p;
    }
}