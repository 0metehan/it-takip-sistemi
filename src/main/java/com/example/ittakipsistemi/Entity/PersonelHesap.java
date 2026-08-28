package com.example.ittakipsistemi.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="personel_hesap")
public class PersonelHesap {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_personel_hesap")
    private int idPersonelHesap;

    @Column(name="hesap_aciklama")
    private String hesapAciklama;

    @Column(name="ad_soyad")
    private String adSoyad;

    @Column(name="hesap_adi")
    private String hesapAdi;

    public String getHesapAdi() {
        return hesapAdi;
    }

    public void setHesapAdi(String hesapAdi) {
        this.hesapAdi = hesapAdi;
    }

    public int getIdPersonelHesap() {
        return idPersonelHesap;
    }

    public void setIdPersonelHesap(int idPersonelHesap) {
        this.idPersonelHesap = idPersonelHesap;
    }

    public String getHesapAciklama() {
        return hesapAciklama;
    }

    public void setHesapAciklama(String hesapAciklama) {
        this.hesapAciklama = hesapAciklama;
    }

    public String getAdSoyad() { return adSoyad; }

    public void setAdSoyad(String adSoyad) { this.adSoyad = adSoyad; }

}
