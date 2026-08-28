package com.example.ittakipsistemi.Repository;

import com.example.ittakipsistemi.Entity.Personel;
import com.example.ittakipsistemi.Entity.Zimmet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ZimmetRepository extends JpaRepository<Zimmet,Integer> {
    @Query("SELECT z FROM Zimmet z WHERE LOWER(z.adSoyad) LIKE LOWER(CONCAT('%', :adSoyad, '%'))")
    List<Zimmet> personelAra(@Param("adSoyad") String adSoyad);

    @Query("SELECT DISTINCT TRIM(z.cihazTuru) FROM Zimmet z ")
    List<String> cihazTuruListele();

    @Query("SELECT z FROM Zimmet z WHERE LOWER(TRIM(z.cihazTuru)) = LOWER(TRIM(:cihazTuru))")
    List<Zimmet> cihazTuruFiltrele(@Param("cihazTuru") String cihazTuru);
}
