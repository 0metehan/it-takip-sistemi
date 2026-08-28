package com.example.ittakipsistemi.Repository;

import com.example.ittakipsistemi.Entity.SatisGecmisi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SatisGecmisiRepository extends JpaRepository<SatisGecmisi, Integer> {

    @Query("SELECT s FROM SatisGecmisi s WHERE s.malzemeAdi=:malzemeAdi")
    List<SatisGecmisi> liste(@Param("malzemeAdi") String malzemeAdi);

    @Query("SELECT DISTINCT s.malzemeAdi FROM SatisGecmisi s ORDER BY s.malzemeAdi")
    List<String> filtre();
}