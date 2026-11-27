package com.mycompany.iuran.model;

import javax.persistence.*;

@Entity
@Table(name = "tb_transaksi")
public class Transaksi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String jenis; // "Iuran"

    @Column(nullable = false)
    private String keterangan; // Nama Warga

    @Column(name = "no_rumah", nullable = false)
    private String noRumah; // No. Rumah / Blok

    @Column(nullable = false)
    private String bulan;

    @Column(nullable = false)
    private int tahun;

    @Column(nullable = false)
    private int nominal;

    public Transaksi() {}

    public Transaksi(String jenis, String keterangan, String noRumah, String bulan, int tahun, int nominal) {
        this.jenis = jenis;
        this.keterangan = keterangan;
        this.noRumah = noRumah;
        this.bulan = bulan;
        this.tahun = tahun;
        this.nominal = nominal;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getJenis() { return jenis; }
    public void setJenis(String jenis) { this.jenis = jenis; }
    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }
    public String getNoRumah() { return noRumah; }
    public void setNoRumah(String noRumah) { this.noRumah = noRumah; }
    public String getBulan() { return bulan; }
    public void setBulan(String bulan) { this.bulan = bulan; }
    public int getTahun() { return tahun; }
    public void setTahun(int tahun) { this.tahun = tahun; }
    public int getNominal() { return nominal; }
    public void setNominal(int nominal) { this.nominal = nominal; }
}
