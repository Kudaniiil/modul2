package prakpbo.Repository;

import prakpbo.Database.Database;
import prakpbo.models.mahasiswa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import prakpbo.Database.Database;
import prakpbo.models.mahasiswa;


public class mahasiswaRepository {
     private static final Connection conn;

    static {
        conn = Database.connect();
    }

    // CREATE
    public static void addMahasiswa(mahasiswa mhs) {
        String sql = "INSERT INTO mahasiswa (nim, nama) VALUES (?, ?)";
        try {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, mhs.nim);
            preparedStatement.setString(2, mhs.nama);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ ALL
    public static List<mahasiswa> getAllm() {
        List<mahasiswa> result = new ArrayList<>();
        String sql = "SELECT nim, nama FROM mahasiswa";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet resultSet = stmt.executeQuery();
            
            while (resultSet.next()) {
                result.add(new mahasiswa(resultSet.getString("nim"), resultSet.getString("nama")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    // READ BY NIM
    public static mahasiswa getMahasiswaByNim(String nim) {
        String sql = "SELECT nim, nama FROM mahasiswa WHERE nim = ?";
        try {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, nim);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return new mahasiswa(resultSet.getString("nim"), resultSet.getString("nama"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // UPDATE
    public static void updateMahasiswa(mahasiswa mhs) {
        String sql = "UPDATE mahasiswa SET nama = ? WHERE nim = ?";
        try {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, mhs.nama);
            preparedStatement.setString(2, mhs.nim);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deleteMahasiswa(String nim) {
        String sql = "DELETE FROM mahasiswa WHERE nim = ?";
        try {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, nim);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<mahasiswa> getAllMahasiswa() {
         List<mahasiswa> result = new ArrayList<>();
    String sql = "SELECT nim, nama FROM mahasiswa"; // Query untuk ambil semua mahasiswa

    try (Connection conn = Database.connect(); // Pastikan koneksi ada
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet resultSet = stmt.executeQuery()) {

        // Loop sebanyak data yang ditemukan
        while (resultSet.next()) {
            // Buat objek mahasiswa baru dari data di tabel
            mahasiswa mhs = new mahasiswa(resultSet.getString("nim"), resultSet.getString("nama"));
            result.add(mhs); // Tambahkan ke list
        }
    } catch (SQLException e) {
        e.printStackTrace(); // Tampilkan jika ada error SQL
    }
    
    return result;
    }
}
