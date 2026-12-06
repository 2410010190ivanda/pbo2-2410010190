package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CrudAnggotaKonsol {

    public static void main(String[] args) throws SQLException {

        tampilkanSemua();
        int id = tambah(
                "2410099999",
                "Muhammad Ivanda Stevhany",
                "Teknik Informatika",
                "ivanda@contoh.com"
        );

        System.out.println("\nAnggota berhasil ditambahkan dengan ID: " + id);

        tampilkanSemua();

        cariNama("Ivanda");

        ubahEmail("2410099999", "ivanda@gmail.com");
        tampilkanSemua();
        
        hapusNpm("2410099999");
        tampilkanSemua();

        try {
            hapusNpm("2410010001");
        } catch (SQLException e) {
            System.out.println("\nPenghapusan ditolak MySQL: "
                    + e.getMessage());
        }
    }

    static int tambah(String npm, String nama,
            String prodi, String email) throws SQLException {

        String sql = "INSERT INTO anggota (npm, nama, prodi, email) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiDatabase.buka(); PreparedStatement ps = conn.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            ps.setString(4, email);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    static void tampilkanSemua() throws SQLException {

        String sql = "SELECT npm, nama, prodi FROM anggota ORDER BY npm";

        try (Connection conn = KoneksiDatabase.buka(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            System.out.println("\n=== DAFTAR ANGGOTA ===");

            while (rs.next()) {
                System.out.printf("%s | %s | %s%n",
                        rs.getString("npm"),
                        rs.getString("nama"),
                        rs.getString("prodi"));
            }
        }
    }

    static void cariNama(String kata) throws SQLException {

        String sql = "SELECT npm, nama, prodi FROM anggota "
                + "WHERE nama LIKE ? ORDER BY npm";

        try (Connection conn = KoneksiDatabase.buka(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + kata + "%");

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n=== HASIL PENCARIAN ===");

                while (rs.next()) {
                    System.out.printf("%s | %s | %s%n",
                            rs.getString("npm"),
                            rs.getString("nama"),
                            rs.getString("prodi"));
                }
            }
        }
    }

    static void ubahEmail(String npm, String email)
            throws SQLException {

        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";

        try (Connection conn = KoneksiDatabase.buka(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, npm);

            int baris = ps.executeUpdate();

            System.out.println("\nEmail diubah, baris terpengaruh: "
                    + baris);
        }
    }

    static void hapusNpm(String npm) throws SQLException {

        String sql = "DELETE FROM anggota WHERE npm = ?";

        try (Connection conn = KoneksiDatabase.buka(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, npm);

            int baris = ps.executeUpdate();

            System.out.println("\nAnggota dihapus, baris terpengaruh: "
                    + baris);
        }
    }
}
