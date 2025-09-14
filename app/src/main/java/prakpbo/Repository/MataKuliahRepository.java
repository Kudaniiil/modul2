package prakpbo.Repository;

import prakpbo.Database.Database;
import prakpbo.models.mataKuliah;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MataKuliahRepository {
    private Connection conn = Database.connect();

    // Create
    public void addMataKuliah(mataKuliah mk) throws SQLException {
        String sql = "INSERT INTO mata_kuliah (kode, nama, sks) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, mk.kode);
        ps.setString(2, mk.nama);
        ps.setInt(3, mk.sks);
        ps.executeUpdate();
    }

    // Read All
    public List<mataKuliah> getAllMataKuliah() throws SQLException {
        List<mataKuliah> mkList = new ArrayList<>();
        String sql = "SELECT * FROM mata_kuliah";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            mkList.add(new mataKuliah(rs.getString("kode"), rs.getString("nama"), rs.getInt("sks")));
        }
        return mkList;
    }

    // Delete
    public void deleteMataKuliah(String kode) throws SQLException {
        String sql = "DELETE FROM mata_kuliah WHERE kode = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, kode);
        ps.executeUpdate();
    }
}
