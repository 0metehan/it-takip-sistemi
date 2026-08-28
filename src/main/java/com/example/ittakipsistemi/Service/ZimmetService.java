package com.example.ittakipsistemi.Service;

import com.example.ittakipsistemi.Entity.Zimmet;
import com.example.ittakipsistemi.Repository.PersonelRepository;
import com.example.ittakipsistemi.Repository.ZimmetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZimmetService {
    private final ZimmetRepository repository;

    public ZimmetService(ZimmetRepository repository) {
        this.repository = repository;
    }

    public List<Zimmet> zimmetGetir(){
        return repository.findAll();
    }

    public List<Zimmet> personelAra(String adSoyad){
        return repository.personelAra(adSoyad);
    }

    public void personelSil(int idZimmet){
        repository.deleteById(idZimmet);
    }

    public Zimmet zimmetEkle(Zimmet yeniZimmet){
        return repository.save(yeniZimmet);
    }
    public Zimmet zimmetGuncelle(int idZimmet , Zimmet guncelZimmet){
        Zimmet mevcut = repository.findById(idZimmet)
                .orElseThrow(()-> new RuntimeException("Personel Bulunamadı: "));

        mevcut.setAdSoyad(guncelZimmet.getAdSoyad());
        mevcut.setCihazAciklama(guncelZimmet.getCihazAciklama());
        mevcut.setCihazTuru(guncelZimmet.getCihazTuru());

        return repository.save(mevcut);
    }

    public List<String> cihazTuruListele(){
        return repository.cihazTuruListele();
    }

    public List<Zimmet> cihazTuruFiltrele(String cihazTuru){
        return repository.cihazTuruFiltrele(cihazTuru);
    }
}
