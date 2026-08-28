package com.example.ittakipsistemi.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="zimmet")
public class Zimmet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_zimmet")
    private int idZimmet;

    @Column(name="cihaz_turu")
    private String cihazTuru;

    @Column(name="cihaz_aciklama")
    private String cihazAciklama;

    @Column(name="ad_soyad")
    private String adSoyad;

    public String getAdSoyad() { return adSoyad; }
    public void setAdSoyad(String adSoyad) { this.adSoyad = adSoyad; }

    public int getIdZimmet() {
        return idZimmet;
    }

    public void setIdZimmet(int idZimmet) {
        this.idZimmet = idZimmet;
    }

    public String getCihazTuru() {
        return cihazTuru;
    }

    public void setCihazTuru(String cihazTuru) {
        this.cihazTuru = cihazTuru;
    }

    public String getCihazAciklama() {
        return cihazAciklama;
    }

    public void setCihazAciklama(String cihazAciklama) {
        this.cihazAciklama = cihazAciklama;
    }


}
