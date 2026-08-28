package com.example.ittakipsistemi.Entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "satis_gecmisi")
public class SatisGecmisi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_satis_gecmisi")
    private int idSatisGecmisi;

    @Column(name = "tarih")
    private String tarih;

    @Column(name = "departman")
    private String departman;

    @Column(name = "malzeme_adi")
    private String malzemeAdi;

    @Column(name = "malzeme_ozellik")
    private String malzemeOzellik;

    @Column(name = "miktar")
    private int miktar;

    @Column(name = "birim_fiyat")
    private BigDecimal birimFiyat;

    public int getIdSatisGecmisi() {
        return idSatisGecmisi;
    }

    public void setIdSatisGecmisi(int idSatisGecmisi) {
        this.idSatisGecmisi = idSatisGecmisi;
    }

    public String getDepartman() {
        return departman;
    }

    public void setDepartman(String departman) {
        this.departman = departman;
    }

    public String getTarih() {
        return tarih;
    }

    public void setTarih(String tarih) {
        this.tarih = tarih;
    }

    public String getMalzemeAdi() {
        return malzemeAdi;
    }

    public void setMalzemeAdi(String malzemeAdi) {
        this.malzemeAdi = malzemeAdi;
    }

    public String getMalzemeOzellik() {
        return malzemeOzellik;
    }

    public void setMalzemeOzellik(String malzemeOzellik) {
        this.malzemeOzellik = malzemeOzellik;
    }

    public int getMiktar() {
        return miktar;
    }

    public void setMiktar(int miktar) {
        this.miktar = miktar;
    }

    public BigDecimal getBirimFiyat() {
        return birimFiyat;
    }

    public void setBirimFiyat(BigDecimal birimFiyat) {
        this.birimFiyat = birimFiyat;
    }
}