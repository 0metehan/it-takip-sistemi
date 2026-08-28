package com.example.ittakipsistemi.Repository;

import com.example.ittakipsistemi.Entity.PersonelHesap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PersonelHesapRepository extends JpaRepository<PersonelHesap,Integer> {
    @Query("SELECT p FROM PersonelHesap p WHERE LOWER(p.adSoyad) LIKE LOWER(CONCAT('%', :adSoyad, '%'))")
    List<PersonelHesap> personelAra(@Param("adSoyad") String adSoyad);

    @Query("SELECT DISTINCT p.hesapAdi FROM PersonelHesap p ")
    List<String> hesapListele();

    @Query("SELECT p FROM PersonelHesap p WHERE LOWER(TRIM(p.hesapAdi)) = LOWER(TRIM(:hesapAdi))")
    List<PersonelHesap> hesapFiltrele(@Param("hesapAdi") String hesapAdi);
}

