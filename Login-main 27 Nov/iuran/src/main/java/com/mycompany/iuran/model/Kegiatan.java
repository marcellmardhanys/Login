package com.mycompany.iuran.model;

import javax.persistence.*;

@Entity
@Table(name = "tb_kegiatan")
public class Kegiatan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nama_kegiatan", nullable = false)
    private String namaKegiatan;

    @Column(nullable = false)
    private String bulan;

    @Column(nullable = false)
    private int tahun;

    @Column(name = "estimasi_biaya", nullable = false)
    private int estimasiBiaya;

    public Kegiatan() {}

    public Kegiatan(String namaKegiatan, String bulan, int tahun, int estimasiBiaya) {
        this.namaKegiatan = namaKegiatan;
        this.bulan = bulan;
        this.tahun = tahun;
        this.estimasiBiaya = estimasiBiaya;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNamaKegiatan() { return namaKegiatan; }
    public void setNamaKegiatan(String namaKegiatan) { this.namaKegiatan = namaKegiatan; }
    public String getBulan() { return bulan; }
    public void setBulan(String bulan) { this.bulan = bulan; }
    public int getTahun() { return tahun; }
    public void setTahun(int tahun) { this.tahun = tahun; }
    public int getEstimasiBiaya() { return estimasiBiaya; }
    public void setEstimasiBiaya(int estimasiBiaya) { this.estimasiBiaya = estimasiBiaya; }
}
