package repository;

import models.Categoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaRepositoryJdbcImplemt implements Repository<Categoria> {

    private Connection conn;

    public CategoriaRepositoryJdbcImplemt(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List<Categoria> listar() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();

        String sql = "SELECT * FROM categoria";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Categoria c = getCategoria(rs);
                categorias.add(c);
            }
        }

        return categorias;
    }

    @Override
    public Categoria porId(Long id) throws SQLException {
        Categoria categoria = null;

        String sql = "SELECT * FROM categoria WHERE idcategoria = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    categoria = getCategoria(rs);
                }
            }
        }

        return categoria;
    }

    @Override
    public void guardar(Categoria categoria) throws SQLException {
        String sql;

        boolean esUpdate = categoria.getIdCategoria() != null && categoria.getIdCategoria() > 0;

        if (esUpdate) {
            sql = "UPDATE categoria SET nombre=?, descripcion=?, condicion=? WHERE idcategoria=?";
        } else {
            sql = "INSERT INTO categoria(nombre, descripcion, condicion) VALUES (?, ?, 1)";
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, categoria.getNombre());
            ps.setString(2, categoria.getDescripcion());

            if (esUpdate) {
                ps.setInt(3, categoria.getCondicion());
                ps.setLong(4, categoria.getIdCategoria());
            }

            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(Long id) throws SQLException {
        String sql = "DELETE FROM categoria WHERE idcategoria=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    // ============================
    // DESACTIVAR CATEGORÍA
    // ============================
    @Override
    public void desactivar(Long id) throws SQLException {
        String sql = "UPDATE categoria SET condicion = 0 WHERE idcategoria = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    // ============================
    // ACTIVAR CATEGORÍA
    // ============================
    @Override
    public void activar(Long id) throws SQLException {
        String sql = "UPDATE categoria SET condicion = 1 WHERE idcategoria = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    // ============================
    // MAPEAR RESULTSET A OBJETO
    // ============================
    private static Categoria getCategoria(ResultSet rs) throws SQLException {
        Categoria c = new Categoria();
        c.setIdCategoria(rs.getLong("idcategoria"));
        c.setNombre(rs.getString("nombre"));
        c.setDescripcion(rs.getString("descripcion"));
        c.setCondicion(rs.getInt("condicion"));
        return c;
    }
}
