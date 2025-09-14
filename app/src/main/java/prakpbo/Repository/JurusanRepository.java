package prakpbo.Repository;

import prakpbo.Database.Database;
import prakpbo.models.jurusan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JurusanRepository {
     private Connection conn = Database.connect();

    // Create
    public void addJurusan(jurusan jurusan) throws SQLException {
        String sql = "INSERT INTO jurusan (kode, nama) VALUES (?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, jurusan.kode);
        ps.setString(2, jurusan.nama);
        ps.executeUpdate();
    }

    // Read
    public List<jurusan> getAllJurusan() throws SQLException {
        List<jurusan> jurusanList = new ArrayList<>();
        String sql = "SELECT * FROM jurusan";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            jurusanList.add(new jurusan(rs.getString("kode"), rs.getString("nama")));
        }
        return jurusanList;
    }
    
    // Delete
    public void deleteJurusan(String kode) throws SQLException {
        String sql = "DELETE FROM jurusan WHERE kode = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, kode);
        ps.executeUpdate();
    }
}
