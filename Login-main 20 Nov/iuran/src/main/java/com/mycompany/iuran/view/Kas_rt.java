package com.mycompany.iuran.view;

import com.mycompany.iuran.controller.IuranController;
import com.mycompany.iuran.model.Transaksi;
import com.mycompany.iuran.model.Warga;
import java.awt.CardLayout;
import java.sql.Connection;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.sql.DataSource;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Kas_rt extends javax.swing.JFrame {

    private final IuranController controller = new IuranController();
    private static final String[] DAFTAR_BULAN = {
        "Januari", "Februari", "Maret", "April", "Mei", "Juni",
        "Juli", "Agustus", "September", "Oktober", "November", "Desember"
    };

    public Kas_rt() {
        initComponents();
        setLocationRelativeTo(null);
        cmbBulanIuran.setModel(new javax.swing.DefaultComboBoxModel<>(DAFTAR_BULAN));
        cmbBulanDari.setModel(new javax.swing.DefaultComboBoxModel<>(DAFTAR_BULAN));
        cmbBulanSampai.setModel(new javax.swing.DefaultComboBoxModel<>(DAFTAR_BULAN));

        int tahunSekarang = java.time.Year.now().getValue();
        txtTahunIuran.setText(String.valueOf(tahunSekarang));
        cmbBulanDari.setSelectedIndex(0);
        txtTahunDari.setText(String.valueOf(tahunSekarang));
        cmbBulanSampai.setSelectedIndex(11);
        txtTahunSampai.setText(String.valueOf(tahunSekarang));

        segarkanData();
    }

    private int bulanKeAngka(String namaBulan) {
        if (namaBulan == null) return 1;
        for (int i = 0; i < DAFTAR_BULAN.length; i++) {
            if (DAFTAR_BULAN[i].equalsIgnoreCase(namaBulan.trim())) {
                return i + 1;
            }
        }
        return 1;
    }

    private void segarkanData() {
        DefaultTableModel modelWarga = (DefaultTableModel) tblWarga.getModel();
        modelWarga.setRowCount(0);
        for (Warga w : controller.getListWarga()) {
            modelWarga.addRow(new Object[]{w.getId(), w.getNoKk(), w.getNamaKk(), w.getNoRumah()});
        }
    }

    private void muatTabelSetoran(boolean gunakanFilter) {
        DefaultTableModel modelSetoran = (DefaultTableModel) tblSetoranIuran.getModel();
        modelSetoran.setRowCount(0);

        String keywordNama = txtCariNamaWarga.getText().trim().toLowerCase();
        int periodeAwal = 200001;
        int periodeAkhir = 210012;

        if (gunakanFilter) {
            try {
                int tahunDari = Integer.parseInt(txtTahunDari.getText().trim());
                int tahunSampai = Integer.parseInt(txtTahunSampai.getText().trim());
                int bulanDari = cmbBulanDari.getSelectedIndex() + 1;
                int bulanSampai = cmbBulanSampai.getSelectedIndex() + 1;

                periodeAwal = tahunDari * 100 + bulanDari;
                periodeAkhir = tahunSampai * 100 + bulanSampai;

                if (periodeAwal > periodeAkhir) {
                    JOptionPane.showMessageDialog(this, "Rentang waktu awal tidak boleh lebih besar dari rentang waktu akhir!");
                    return;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Tahun pada filter rentang waktu harus berupa angka!");
                return;
            }
        }

        NumberFormat nf = NumberFormat.getIntegerInstance(new Locale("id", "ID"));
        long totalSetoran = 0;

        List<Transaksi> listTransaksi = controller.getListTransaksi();
        for (Transaksi t : listTransaksi) {
            if (!"Iuran".equalsIgnoreCase(t.getJenis())) {
                continue;
            }
            if (gunakanFilter) {
                if (!keywordNama.isEmpty() && !t.getKeterangan().toLowerCase().contains(keywordNama)) {
                    continue;
                }
                int periodeItem = t.getTahun() * 100 + bulanKeAngka(t.getBulan());
                if (periodeItem < periodeAwal || periodeItem > periodeAkhir) {
                    continue;
                }
            }
            modelSetoran.addRow(new Object[]{
                t.getId(),
                t.getKeterangan(),
                t.getNoRumah(),
                t.getBulan(),
                t.getTahun(),
                "Rp " + nf.format(t.getNominal())
            });
            totalSetoran += t.getNominal();
        }

        lblTotalSetoran.setText("Total Setoran: Rp " + nf.format(totalSetoran));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelSidebar = new javax.swing.JPanel();
        btnMenuWarga = new javax.swing.JButton();
        btnMenuIuran = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        panelUtama = new javax.swing.JPanel();
        cardWarga = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtNoKk = new javax.swing.JTextField();
        txtNamaKk = new javax.swing.JTextField();
        txtNoRumah = new javax.swing.JTextField();
        btnSimpanWarga = new javax.swing.JButton();
        btnHapusWarga = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblWarga = new javax.swing.JTable();
        cardIuran = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        lblNoRumahIuran = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtNamaWargaIuran = new javax.swing.JTextField();
        txtNoRumahIuran = new javax.swing.JTextField();
        cmbBulanIuran = new javax.swing.JComboBox<>();
        txtTahunIuran = new javax.swing.JTextField();
        txtNominalIuran = new javax.swing.JTextField();
        btnSimpanIuran = new javax.swing.JButton();
        cardLaporan = new javax.swing.JPanel();
        lblJudulLaporan = new javax.swing.JLabel();
        lblCariNama = new javax.swing.JLabel();
        txtCariNamaWarga = new javax.swing.JTextField();
        lblDari = new javax.swing.JLabel();
        cmbBulanDari = new javax.swing.JComboBox<>();
        txtTahunDari = new javax.swing.JTextField();
        lblSampai = new javax.swing.JLabel();
        cmbBulanSampai = new javax.swing.JComboBox<>();
        txtTahunSampai = new javax.swing.JTextField();
        btnCariIuran = new javax.swing.JButton();
        btnResetFilter = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblSetoranIuran = new javax.swing.JTable();
        lblTotalSetoran = new javax.swing.JLabel();
        btnCetakJasper = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Menu Utama - Pengelolaan Data Warga & Iuran RT (Spring Framework)");

        panelSidebar.setLayout(new java.awt.GridLayout(4, 1, 5, 10));

        btnMenuWarga.setText("1. Data Warga");
        btnMenuWarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuWargaActionPerformed(evt);
            }
        });
        panelSidebar.add(btnMenuWarga);

        btnMenuIuran.setText("2. Pencatatan Iuran");
        btnMenuIuran.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuIuranActionPerformed(evt);
            }
        });
        panelSidebar.add(btnMenuIuran);

        jButton1.setText("3. Data & Cetak Iuran");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        panelSidebar.add(jButton1);

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        panelSidebar.add(btnLogout);

        getContentPane().add(panelSidebar, java.awt.BorderLayout.LINE_START);

        panelUtama.setLayout(new java.awt.CardLayout());

        jLabel1.setText("No. KK:");

        jLabel2.setText("Nama Kepala Keluarga:");

        jLabel3.setText("No. Rumah:");

        btnSimpanWarga.setText("Simpan Data Warga");
        btnSimpanWarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanWargaActionPerformed(evt);
            }
        });

        btnHapusWarga.setText("Hapus Data Warga");
        btnHapusWarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusWargaActionPerformed(evt);
            }
        });

        tblWarga.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "No. KK", "Nama KK", "No. Rumah"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblWarga);

        javax.swing.GroupLayout cardWargaLayout = new javax.swing.GroupLayout(cardWarga);
        cardWarga.setLayout(cardWargaLayout);
        cardWargaLayout.setHorizontalGroup(
            cardWargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardWargaLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(cardWargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(cardWargaLayout.createSequentialGroup()
                        .addGroup(cardWargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(25, 25, 25)
                        .addGroup(cardWargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(cardWargaLayout.createSequentialGroup()
                                .addComponent(btnSimpanWarga)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnHapusWarga))
                            .addGroup(cardWargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtNoKk, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                .addComponent(txtNamaKk)
                                .addComponent(txtNoRumah)))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        cardWargaLayout.setVerticalGroup(
            cardWargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardWargaLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(cardWargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtNoKk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(cardWargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNamaKk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(cardWargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtNoRumah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(cardWargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpanWarga)
                    .addComponent(btnHapusWarga))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        panelUtama.add(cardWarga, "cardWarga");

        jLabel4.setText("Nama Warga:");

        lblNoRumahIuran.setText("No. Rumah:");

        jLabel5.setText("Bulan Iuran:");

        jLabel7.setText("Tahun Iuran:");

        jLabel6.setText("Nominal (Rp):");

        btnSimpanIuran.setText("Simpan Iuran (Spring)");
        btnSimpanIuran.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanIuranActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout cardIuranLayout = new javax.swing.GroupLayout(cardIuran);
        cardIuran.setLayout(cardIuranLayout);
        cardIuranLayout.setHorizontalGroup(
            cardIuranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardIuranLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(cardIuranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(lblNoRumahIuran)
                    .addComponent(jLabel5)
                    .addComponent(jLabel7)
                    .addComponent(jLabel6))
                .addGap(35, 35, 35)
                .addGroup(cardIuranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnSimpanIuran)
                    .addComponent(txtNamaWargaIuran, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                    .addComponent(txtNoRumahIuran)
                    .addComponent(cmbBulanIuran, 0, 200, Short.MAX_VALUE)
                    .addComponent(txtTahunIuran, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                    .addComponent(txtNominalIuran))
                .addContainerGap(270, Short.MAX_VALUE))
        );
        cardIuranLayout.setVerticalGroup(
            cardIuranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardIuranLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(cardIuranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtNamaWargaIuran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(cardIuranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNoRumahIuran)
                    .addComponent(txtNoRumahIuran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(cardIuranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cmbBulanIuran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(cardIuranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtTahunIuran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(cardIuranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtNominalIuran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnSimpanIuran)
                .addContainerGap(175, Short.MAX_VALUE))
        );

        panelUtama.add(cardIuran, "cardIuran");

        lblJudulLaporan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblJudulLaporan.setText("DATA SETORAN IURAN WARGA");

        lblCariNama.setText("Nama Warga:");

        lblDari.setText("Dari:");

        lblSampai.setText("Sampai:");

        btnCariIuran.setText("Cari / Filter");
        btnCariIuran.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariIuranActionPerformed(evt);
            }
        });

        btnResetFilter.setText("Tampilkan Semua");
        btnResetFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetFilterActionPerformed(evt);
            }
        });

        tblSetoranIuran.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nama Warga", "No. Rumah", "Bulan", "Tahun", "Nominal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblSetoranIuran);

        lblTotalSetoran.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTotalSetoran.setText("Total Setoran: Rp 0");

        btnCetakJasper.setText("Cetak Laporan (Jasper)");
        btnCetakJasper.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakJasperActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout cardLaporanLayout = new javax.swing.GroupLayout(cardLaporan);
        cardLaporan.setLayout(cardLaporanLayout);
        cardLaporanLayout.setHorizontalGroup(
            cardLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardLaporanLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(cardLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblJudulLaporan)
                    .addGroup(cardLaporanLayout.createSequentialGroup()
                        .addGroup(cardLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCariNama)
                            .addComponent(lblDari))
                        .addGap(12, 12, 12)
                        .addGroup(cardLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(cardLaporanLayout.createSequentialGroup()
                                .addComponent(cmbBulanDari, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTahunDari, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lblSampai)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbBulanSampai, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTahunSampai, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(cardLaporanLayout.createSequentialGroup()
                                .addComponent(txtCariNamaWarga, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnCariIuran)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnResetFilter))))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(cardLaporanLayout.createSequentialGroup()
                        .addComponent(lblTotalSetoran)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCetakJasper)))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        cardLaporanLayout.setVerticalGroup(
            cardLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardLaporanLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblJudulLaporan)
                .addGap(12, 12, 12)
                .addGroup(cardLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCariNama)
                    .addComponent(txtCariNamaWarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCariIuran)
                    .addComponent(btnResetFilter))
                .addGap(10, 10, 10)
                .addGroup(cardLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDari)
                    .addComponent(cmbBulanDari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTahunDari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSampai)
                    .addComponent(cmbBulanSampai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTahunSampai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(cardLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotalSetoran)
                    .addComponent(btnCetakJasper))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        panelUtama.add(cardLaporan, "cardLaporan");

        getContentPane().add(panelUtama, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMenuWargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuWargaActionPerformed
        CardLayout cl = (CardLayout) panelUtama.getLayout();
        cl.show(panelUtama, "cardWarga");
        segarkanData();
    }//GEN-LAST:event_btnMenuWargaActionPerformed

    private void btnMenuIuranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuIuranActionPerformed
        CardLayout cl = (CardLayout) panelUtama.getLayout();
        cl.show(panelUtama, "cardIuran");
    }//GEN-LAST:event_btnMenuIuranActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        new login().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnSimpanWargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanWargaActionPerformed
        if (txtNoKk.getText().trim().isEmpty() || txtNamaKk.getText().trim().isEmpty() || txtNoRumah.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom data warga harus diisi!");
            return;
        }
        if (controller.simpanWarga(new Warga(txtNoKk.getText().trim(), txtNamaKk.getText().trim(), txtNoRumah.getText().trim()))) {
            JOptionPane.showMessageDialog(this, "Data Warga Tersimpan!");
            txtNoKk.setText(""); txtNamaKk.setText(""); txtNoRumah.setText("");
            segarkanData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan warga!");
        }
    }//GEN-LAST:event_btnSimpanWargaActionPerformed

    private void btnHapusWargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusWargaActionPerformed
        int barisDipilih = tblWarga.getSelectedRow();
        if (barisDipilih == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris data warga pada tabel yang ingin dihapus terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idWarga = Integer.parseInt(tblWarga.getValueAt(barisDipilih, 0).toString());
        String namaWarga = tblWarga.getValueAt(barisDipilih, 2).toString();

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus data warga \"" + namaWarga + "\" (ID: " + idWarga + ")?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            if (controller.hapusWarga(idWarga)) {
                JOptionPane.showMessageDialog(this, "Data warga berhasil dihapus!");
                segarkanData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data warga!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnHapusWargaActionPerformed

    private void btnSimpanIuranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanIuranActionPerformed
        try {
            String namaWarga = txtNamaWargaIuran.getText().trim();
            String noRumah = txtNoRumahIuran.getText().trim();
            String bulan = (String) cmbBulanIuran.getSelectedItem();
            int tahun = Integer.parseInt(txtTahunIuran.getText().trim());
            int nom = Integer.parseInt(txtNominalIuran.getText().trim());

            if (namaWarga.isEmpty() || noRumah.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama Warga dan No. Rumah tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (tahun < 2000 || tahun > 2100) {
                JOptionPane.showMessageDialog(this, "Masukkan tahun yang valid (contoh: 2026)!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Validasi apakah Nama Warga dan No. Rumah terdaftar di tb_warga
            if (!controller.cekWargaTerdaftar(namaWarga, noRumah)) {
                JOptionPane.showMessageDialog(
                    this,
                    "Data warga tidak ditemukan!\nPastikan Nama Warga (\"" + namaWarga + "\") dan No. Rumah (\"" + noRumah + "\") sudah terdaftar di menu 1. Data Warga.",
                    "Warga Tidak Terdaftar",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            controller.simpanTransaksiIuran(new Transaksi("Iuran", namaWarga, noRumah, bulan, tahun, nom));
            JOptionPane.showMessageDialog(this, "Iuran " + namaWarga + " (" + noRumah + ") bulan " + bulan + " " + tahun + " Berhasil Disimpan!");
            txtNamaWargaIuran.setText("");
            txtNoRumahIuran.setText("");
            txtNominalIuran.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Tahun dan Nominal harus berupa angka!", "Validasi", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnSimpanIuranActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        CardLayout cl = (CardLayout) panelUtama.getLayout();
        cl.show(panelUtama, "cardLaporan");
        muatTabelSetoran(false);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnCariIuranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariIuranActionPerformed
        muatTabelSetoran(true);
    }//GEN-LAST:event_btnCariIuranActionPerformed

    private void btnResetFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetFilterActionPerformed
        txtCariNamaWarga.setText("");
        int tahunSekarang = java.time.Year.now().getValue();
        cmbBulanDari.setSelectedIndex(0);
        txtTahunDari.setText(String.valueOf(tahunSekarang));
        cmbBulanSampai.setSelectedIndex(11);
        txtTahunSampai.setText(String.valueOf(tahunSekarang));
        muatTabelSetoran(false);
    }//GEN-LAST:event_btnResetFilterActionPerformed

    private void btnCetakJasperActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakJasperActionPerformed
        String reportPath = "src/main/java/reports/iuran.jrxml";
        try {
            int tahunDari = Integer.parseInt(txtTahunDari.getText().trim());
            int tahunSampai = Integer.parseInt(txtTahunSampai.getText().trim());
            int bulanDari = cmbBulanDari.getSelectedIndex() + 1;
            int bulanSampai = cmbBulanSampai.getSelectedIndex() + 1;

            int periodeAwal = tahunDari * 100 + bulanDari;
            int periodeAkhir = tahunSampai * 100 + bulanSampai;

            if (periodeAwal > periodeAkhir) {
                JOptionPane.showMessageDialog(this, "Rentang waktu awal tidak boleh lebih besar dari rentang waktu akhir!");
                return;
            }

            String keywordNama = txtCariNamaWarga.getText().trim();
            String paramNama = keywordNama.isEmpty() ? "%%" : "%" + keywordNama + "%";
            String ketFilter = "Periode: " + cmbBulanDari.getSelectedItem() + " " + tahunDari
                    + " s/d " + cmbBulanSampai.getSelectedItem() + " " + tahunSampai
                    + (keywordNama.isEmpty() ? " | Semua Warga" : " | Warga: " + keywordNama);

            ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
            JasperReport jr = JasperCompileManager.compileReport(reportPath);
            DataSource ds = context.getBean("dataSource", DataSource.class);

            try (Connection conn = ds.getConnection()) {
                Map<String, Object> param = new HashMap<>();
                param.put("P_NAMA", paramNama);
                param.put("P_PERIODE_AWAL", periodeAwal);
                param.put("P_PERIODE_AKHIR", periodeAkhir);
                param.put("P_KETERANGAN_FILTER", ketFilter);

                JasperPrint jp = JasperFillManager.fillReport(jr, param, conn);
                JasperViewer.viewReport(jp, false);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Tahun pada filter harus berupa angka!", "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Gagal mencetak laporan: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnCetakJasperActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Kas_rt().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCariIuran;
    private javax.swing.JButton btnCetakJasper;
    private javax.swing.JButton btnHapusWarga;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMenuIuran;
    private javax.swing.JButton btnMenuWarga;
    private javax.swing.JButton btnResetFilter;
    private javax.swing.JButton btnSimpanIuran;
    private javax.swing.JButton btnSimpanWarga;
    private javax.swing.JPanel cardIuran;
    private javax.swing.JPanel cardLaporan;
    private javax.swing.JPanel cardWarga;
    private javax.swing.JComboBox<String> cmbBulanDari;
    private javax.swing.JComboBox<String> cmbBulanIuran;
    private javax.swing.JComboBox<String> cmbBulanSampai;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblCariNama;
    private javax.swing.JLabel lblDari;
    private javax.swing.JLabel lblJudulLaporan;
    private javax.swing.JLabel lblNoRumahIuran;
    private javax.swing.JLabel lblSampai;
    private javax.swing.JLabel lblTotalSetoran;
    private javax.swing.JPanel panelSidebar;
    private javax.swing.JPanel panelUtama;
    private javax.swing.JTable tblSetoranIuran;
    private javax.swing.JTable tblWarga;
    private javax.swing.JTextField txtCariNamaWarga;
    private javax.swing.JTextField txtNamaKk;
    private javax.swing.JTextField txtNamaWargaIuran;
    private javax.swing.JTextField txtNoKk;
    private javax.swing.JTextField txtNoRumah;
    private javax.swing.JTextField txtNoRumahIuran;
    private javax.swing.JTextField txtNominalIuran;
    private javax.swing.JTextField txtTahunDari;
    private javax.swing.JTextField txtTahunIuran;
    private javax.swing.JTextField txtTahunSampai;
    // End of variables declaration//GEN-END:variables
}
