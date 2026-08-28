package com.example.ittakipsistemi.Repository;

import com.example.ittakipsistemi.Entity.Personel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PersonelRepository extends JpaRepository<Personel,Integer> {

    @Query("SELECT p FROM Personel p WHERE LOWER(p.adSoyad) LIKE LOWER(CONCAT('%', :adSoyad, '%'))")
    List<Personel> personelAra(@Param("adSoyad") String adSoyad);

    @Query("SELECT DISTINCT TRIM(p.departman) FROM Personel p")
    List<String> departmanlariGetir();

    @Query("SELECT p FROM Personel p WHERE LOWER(TRIM(p.departman)) = LOWER(TRIM(:departman))")
    List<Personel> departmanaGoreGetir(@Param("departman") String departman);
}