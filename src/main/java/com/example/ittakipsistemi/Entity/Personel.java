package com.example.ittakipsistemi.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="personel")
public class Personel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_personel")
    private int idPersonel;

    @Column(name="ad_soyad")
    private String adSoyad;

    @Column(name="departman")
    private String departman;

    @Column(name="is_no")
    private String isNo;

    @Column(name="cep_no")
    private String cepNo;

    public int getIdPersonel() {
        return idPersonel;
    }

    public void setIdPersonel(int idPersonel) {
        this.idPersonel = idPersonel;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public void setAdSoyad(String adSoyad) {
        this.adSoyad = adSoyad;
    }

    public String getIsNo() {
        return isNo;
    }

    public void setIsNo(String isNo) {
        this.isNo = isNo;
    }

    public String getDepartman() {
        return departman;
    }

    public void setDepartman(String departman) {
        this.departman = departman;
    }

    public String getCepNo() {
        return cepNo;
    }

    public void setCepNo(String cepNo) {
        this.cepNo = cepNo;
    }
}
