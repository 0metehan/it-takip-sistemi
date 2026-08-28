package com.example.ittakipsistemi.Service;


import com.example.ittakipsistemi.Entity.SatisGecmisi;
import com.example.ittakipsistemi.Repository.SatisGecmisiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SatisGecmisiService {

    private final SatisGecmisiRepository repository;

    public SatisGecmisiService(SatisGecmisiRepository repository) {
        this.repository = repository;
    }

    public List<SatisGecmisi> satisGecmisiGetir(){
        return repository.findAll();
    }

    public SatisGecmisi satisGecmisiEkle(SatisGecmisi yeniSatis){
        return repository.save(yeniSatis);
    }

    public void satisGecmisiSil (Integer idSatisGecmisi){
         repository.deleteById(idSatisGecmisi);
    }

    public SatisGecmisi satisGecmisiGuncelle(Integer idSatisGecmisi , SatisGecmisi guncelSatis){
        SatisGecmisi mevcut = repository.findById(idSatisGecmisi)
                .orElseThrow(()-> new RuntimeException("id bulunamadı: "));

        mevcut.setDepartman(guncelSatis.getDepartman());
        mevcut.setMalzemeAdi(guncelSatis.getMalzemeAdi());
        mevcut.setMalzemeOzellik(guncelSatis.getMalzemeOzellik());
        mevcut.setMiktar(guncelSatis.getMiktar());
        mevcut.setTarih(guncelSatis.getTarih());
        mevcut.setBirimFiyat(guncelSatis.getBirimFiyat());

        return repository.save(mevcut);
    }

    public List<SatisGecmisi> liste(String malzemeAdi){
        return repository.liste(malzemeAdi);
    }

    public List<String> filtre(){
        return repository.filtre();
    }
}
