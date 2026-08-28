package com.example.ittakipsistemi.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="Kamera")
public class Kamera {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_kamera")
    private int idKamera;

    @Column(name= "kamera_no")
    private int kameraNo;

    @Column(name= "kamera_adi")
    private String kameraAdi;

    @Column(name="kamera_ip")
    private String kameraIp;

    @Column(name="kamera_durum")
    private String kameraDurum;

    public String getKameraDurum() {
        return kameraDurum;
    }

    public void setKameraDurum(String kameraDurum) {
        this.kameraDurum = kameraDurum;
    }

    public int getIdKamera() {
        return idKamera;
    }

    public void setIdKamera(int idKamera) {
        this.idKamera = idKamera;
    }

    public int getKameraNo() {
        return kameraNo;
    }

    public void setKameraNo(int kameraNo) {
        this.kameraNo = kameraNo;
    }

    public String getKameraAdi() {
        return kameraAdi;
    }

    public void setKameraAdi(String kameraAdi) {
        this.kameraAdi = kameraAdi;
    }

    public String getKameraIp() {
        return kameraIp;
    }

    public void setKameraIp(String kameraIp) {
        this.kameraIp = kameraIp;
    }
}
