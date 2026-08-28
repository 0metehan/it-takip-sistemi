package com.example.ittakipsistemi.Service;

import com.example.ittakipsistemi.Entity.PersonelHesap;
import com.example.ittakipsistemi.Repository.PersonelHesapRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonelHesapService {
    private final PersonelHesapRepository repository;

    public PersonelHesapService(PersonelHesapRepository repository) {
        this.repository = repository;
    }

    public List<PersonelHesap> personelHesapGetir(){
        return repository.findAll();
    }

    public List<PersonelHesap> personelAra(String adSoyad){
        return repository.personelAra(adSoyad);
    }

    public void personelSil(int idPersonelHesap){
        repository.deleteById(idPersonelHesap);
    }

    public PersonelHesap hesapEkle(PersonelHesap yeniHesap){
        return repository.save(yeniHesap);
    }

    public PersonelHesap hesapGuncelle(int idPersonelHesap ,PersonelHesap guncelHesap){
        PersonelHesap mevcut = repository.findById(idPersonelHesap)
                .orElseThrow(()->new RuntimeException("Personel bulunamadı: "));

        mevcut.setAdSoyad(guncelHesap.getAdSoyad());
        mevcut.setHesapAciklama(guncelHesap.getHesapAciklama());
        mevcut.setHesapAdi(guncelHesap.getHesapAdi());

        return repository.save(mevcut);
    }
    public List<String> hesapListele(){
        return repository.hesapListele();
    }

    public List<PersonelHesap> hesapfiltrele(String hesapAdi){
        return repository.hesapFiltrele(hesapAdi);
    }
}
