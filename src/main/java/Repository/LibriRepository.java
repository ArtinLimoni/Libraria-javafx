package Repository;

import model.Libri;
import java.sql.*;
import java.util.ArrayList;

public class LibriRepository {
    // CRUD -> librat

    public void create(Libri s) throws SQLException {
        String sql = "INSERT INTO librat (titulli, autori, viti, cmimi) VALUES (?, ?, ?, ?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement st = c.prepareStatement(sql)) {
            st.setString(1, s.getTitulli());
            st.setString(2, s.getAutori());
            st.setInt(3, s.getViti());
            st.setDouble(4, s.getCmimi());
            st.executeUpdate();
        }
    }

    public ArrayList<Libri> findAll() throws SQLException {
        ArrayList<Libri> lista = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM librat ORDER BY id")) {
            while (rs.next()) {
                lista.add(new Libri(
                        rs.getInt("id"),
                        rs.getString("titulli"),
                        rs.getString("autori"),
                        rs.getInt("viti"),
                        rs.getDouble("cmimi")));
            }
        }
        return lista;
    }

    public ArrayList<Libri> search(String fjala) throws SQLException {
        ArrayList<Libri> lista = new ArrayList<>();
        String sql = "SELECT * FROM librat WHERE titulli LIKE ? OR autori LIKE ? ORDER BY id";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement st = c.prepareStatement(sql)) {
            st.setString(1, "%" + fjala + "%");
            st.setString(2, "%" + fjala + "%");
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Libri(
                            rs.getInt("id"),
                            rs.getString("titulli"),
                            rs.getString("autori"),
                            rs.getInt("viti"),
                            rs.getDouble("cmimi")));
                }
            }
        }
        return lista;
    }

    public boolean delete(int id) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement()) {
            return st.executeUpdate("DELETE FROM librat WHERE id = " + id) > 0;
        }
    }
}

