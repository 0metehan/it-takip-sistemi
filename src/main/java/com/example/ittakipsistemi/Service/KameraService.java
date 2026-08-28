package com.example.ittakipsistemi.Service;


import com.example.ittakipsistemi.Entity.Kamera;
import com.example.ittakipsistemi.Repository.KameraRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KameraService {

    private final KameraRepository repository;

    public KameraService(KameraRepository repository) {
        this.repository = repository;
    }

    public List<Kamera> kameraGetir(){
        return repository.kameraGetir();
    }

    public void kameraSil(int idKamera){
         repository.deleteById(idKamera);
    }

    public Kamera kameraEkle(Kamera yeniKamera){
        return repository.save(yeniKamera);
    }

    public Kamera kameraGuncelle(int idKamera , Kamera guncelKamera){
        Kamera mevcut = repository.findById(idKamera)
                .orElseThrow(()->new RuntimeException("Kamera Bulunamadı: "));

        mevcut.setKameraAdi(guncelKamera.getKameraAdi());
        mevcut.setKameraNo(guncelKamera.getKameraNo());
        mevcut.setKameraIp(guncelKamera.getKameraIp());
        mevcut.setKameraDurum(guncelKamera.getKameraDurum());

        return repository.save(mevcut);
    }

    public List<Kamera> kameraFiltrele(String arama){
        return repository.kameraFiltrele(arama);
    }

    public List<Kamera> kameraDurumGetir (String kameraDurum){
        return repository.kameraDurumGetir(kameraDurum);
    }


}
