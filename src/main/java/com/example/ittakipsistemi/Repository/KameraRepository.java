package com.example.ittakipsistemi.Repository;

import com.example.ittakipsistemi.Entity.Kamera;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface KameraRepository extends JpaRepository<Kamera, Integer> {

    @Query("SELECT k FROM Kamera k ORDER BY k.kameraNo ASC")
    List<Kamera> kameraGetir();
    
    @Query("SELECT k FROM Kamera k " +
            "WHERE k.kameraAdi LIKE %:arama% OR k.kameraIp LIKE %:arama% " +
            "ORDER BY k.kameraNo ASC")
    List<Kamera> kameraFiltrele(@Param("arama") String arama);

    @Query("SELECT k FROM Kamera k WHERE k.kameraDurum=:kameraDurum")
    List<Kamera> kameraDurumGetir (@Param("kameraDurum")String kameraDurum);


}
