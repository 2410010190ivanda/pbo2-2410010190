package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.awt.print.PrinterException;
import java.nio.file.Path;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.TableModel;

public class PanelLaporan extends javax.swing.JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model kedua JTable
    private final BarisLaporanTableModel peminjamanModel = new BarisLaporanTableModel();
    private final RekapBukuTableModel rekapModel = new RekapBukuTableModel();

    /** Membuat panel baru. */
    public PanelLaporan() {
        initComponents();

        // Kode tambahan yang tidak tersedia di jendela Properties
        dariField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        sampaiField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(200);
        rekapTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        rekapTable.getColumnModel().getColumn(1).setPreferredWidth(280);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        penyaringPanel = new javax.swing.JPanel();
        dariLabel = new javax.swing.JLabel();
        dariField = new javax.swing.JTextField();
        sampaiLabel = new javax.swing.JLabel();
        sampaiField = new javax.swing.JTextField();
        statusLabel = new javax.swing.JLabel();
        statusCombo = new javax.swing.JComboBox<>();
        tampilkanButton = new javax.swing.JButton();
        jenisLaporanTab = new javax.swing.JTabbedPane();
        peminjamanScroll = new javax.swing.JScrollPane();
        peminjamanTable = new javax.swing.JTable();
        rekapScroll = new javax.swing.JScrollPane();
        rekapTable = new javax.swing.JTable();
        bawahPanel = new javax.swing.JPanel();
        ringkasanLabel = new javax.swing.JLabel();
        aksiPanel = new javax.swing.JPanel();
        eksporButton = new javax.swing.JButton();
        cetakButton = new javax.swing.JButton();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 8));

        penyaringPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        dariLabel.setText("Tanggal pinjam dari");
        penyaringPanel.add(dariLabel);

        dariField.setColumns(10);
        penyaringPanel.add(dariField);

        sampaiLabel.setText("sampai");
        penyaringPanel.add(sampaiLabel);

        sampaiField.setColumns(10);
        penyaringPanel.add(sampaiField);

        statusLabel.setText("Status");
        penyaringPanel.add(statusLabel);

        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(StatusPeminjaman.values()));
        penyaringPanel.add(statusCombo);

        tampilkanButton.setText("Tampilkan");
        penyaringPanel.add(tampilkanButton);

        add(penyaringPanel, java.awt.BorderLayout.NORTH);

        peminjamanTable.setModel(peminjamanModel);
        peminjamanScroll.setViewportView(peminjamanTable);

        jenisLaporanTab.addTab("Daftar Peminjaman", peminjamanScroll);

        rekapTable.setModel(rekapModel);
        rekapScroll.setViewportView(rekapTable);

        jenisLaporanTab.addTab("Rekap per Buku", rekapScroll);

        add(jenisLaporanTab, java.awt.BorderLayout.CENTER);

        bawahPanel.setLayout(new java.awt.BorderLayout());
        bawahPanel.add(ringkasanLabel, java.awt.BorderLayout.WEST);

        aksiPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));

        eksporButton.setText("Ekspor CSV");
        aksiPanel.add(eksporButton);

        cetakButton.setText("Cetak");
        aksiPanel.add(cetakButton);

        bawahPanel.add(aksiPanel, java.awt.BorderLayout.EAST);

        add(bawahPanel, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    public JButton getTampilkanButton() {
        return tampilkanButton;
    }

    public JButton getEksporButton() {
        return eksporButton;
    }

    public JButton getCetakButton() {
        return cetakButton;
    }

    public void setRentang(String dari, String sampai) {
        dariField.setText(dari);
        sampaiField.setText(sampai);
    }

    public String getDari() {
        return dariField.getText();
    }

    public String getSampai() {
        return sampaiField.getText();
    }

    public StatusPeminjaman getStatus() {
        return (StatusPeminjaman) statusCombo.getSelectedItem();
    }

    public void tampilkanLaporan(List<BarisLaporan> peminjaman, List<RekapBuku> rekap,
            LocalDate acuan) {
        peminjamanModel.setData(peminjaman, acuan);
        rekapModel.setData(rekap);
    }

    public void tampilkanRingkasan(String teks) {
        ringkasanLabel.setText(teks);
    }

    public String getJudulLaporanAktif() {
        return jenisLaporanTab.getTitleAt(jenisLaporanTab.getSelectedIndex());
    }

    public TableModel getModelAktif() {
        return jenisLaporanTab.getSelectedIndex() == 0 ? peminjamanModel : rekapModel;
    }

    public Path pilihFileCsv(String namaAwal) {
        JFileChooser pemilih = new JFileChooser();
        pemilih.setDialogTitle("Ekspor CSV");
        pemilih.setFileFilter(new FileNameExtensionFilter("File CSV (*.csv)", "csv"));
        pemilih.setSelectedFile(new java.io.File(namaAwal));
        if (pemilih.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        Path file = pemilih.getSelectedFile().toPath();
        if (!file.getFileName().toString().toLowerCase().endsWith(".csv")) {
            file = file.resolveSibling(file.getFileName() + ".csv");
        }
        return file;
    }

    public boolean cetakTabelAktif(String judul) throws PrinterException {
        JTable tabel = jenisLaporanTab.getSelectedIndex() == 0 ? peminjamanTable : rekapTable;
        return tabel.print(JTable.PrintMode.FIT_WIDTH,
                new MessageFormat(judul), new MessageFormat("Halaman {0}"));
    }

    public void tampilkanInfo(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses",
                JOptionPane.ERROR_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel aksiPanel;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JButton cetakButton;
    private javax.swing.JTextField dariField;
    private javax.swing.JLabel dariLabel;
    private javax.swing.JButton eksporButton;
    private javax.swing.JTabbedPane jenisLaporanTab;
    private javax.swing.JScrollPane peminjamanScroll;
    private javax.swing.JTable peminjamanTable;
    private javax.swing.JPanel penyaringPanel;
    private javax.swing.JScrollPane rekapScroll;
    private javax.swing.JTable rekapTable;
    private javax.swing.JLabel ringkasanLabel;
    private javax.swing.JTextField sampaiField;
    private javax.swing.JLabel sampaiLabel;
    private javax.swing.JComboBox<StatusPeminjaman> statusCombo;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JButton tampilkanButton;
    // End of variables declaration//GEN-END:variables
}
