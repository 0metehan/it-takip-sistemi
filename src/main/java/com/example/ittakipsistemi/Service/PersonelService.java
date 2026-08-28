package com.example.ittakipsistemi.Service;

import com.example.ittakipsistemi.Entity.Personel;
import com.example.ittakipsistemi.Repository.PersonelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonelService {

    private final PersonelRepository repository;

    public PersonelService(PersonelRepository repository) {
        this.repository = repository;
    }

    public List<Personel> personelGetir(){
        return repository.findAll();
    }

    public List<Personel> personelAra(String adSoyad){
        return repository.personelAra(adSoyad);
    }

    public void personelSil(int idPersonel){
        repository.deleteById(idPersonel);
    }

    public Personel personelEkle(Personel yeniPersonel){
        return repository.save(yeniPersonel);
    }

    public Personel personelGuncelle(int idPersonel , Personel guncelPersonel){
        Personel mevcut = repository.findById(idPersonel)
                .orElseThrow(()->new RuntimeException("Personel Bulunamadı: "));

        mevcut.setAdSoyad(guncelPersonel.getAdSoyad());
        mevcut.setCepNo(guncelPersonel.getCepNo());
        mevcut.setDepartman(guncelPersonel.getDepartman());
        mevcut.setIsNo(guncelPersonel.getIsNo());

        return repository.save(mevcut);
    }
    public List<String> departmanlariGetir(){
        return repository.departmanlariGetir();
    }
    public List<Personel> departmanaGoreGetir(String departman){
        return repository.departmanaGoreGetir(departman);
    }
}
