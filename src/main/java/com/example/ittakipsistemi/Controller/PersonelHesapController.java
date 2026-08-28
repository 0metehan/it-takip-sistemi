package com.example.ittakipsistemi.Controller;

import com.example.ittakipsistemi.Entity.PersonelHesap;
import com.example.ittakipsistemi.Service.PersonelHesapService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/PersonelHesap")
public class PersonelHesapController {

    private final PersonelHesapService service;

    public PersonelHesapController(PersonelHesapService service) {
        this.service = service;
    }

    @GetMapping("/getir")
    public List<PersonelHesap> personelHesapGetir(){
        return service.personelHesapGetir();
    }

    @GetMapping("/ara/{adSoyad}")
    public List<PersonelHesap> personelAra(@PathVariable String adSoyad){
        return service.personelAra(adSoyad);
    }

    @DeleteMapping("/sil")
    public void personelSil(@RequestParam int idPersonelHesap){
        service.personelSil(idPersonelHesap);
    }

    @PostMapping("/ekle")
    public PersonelHesap hesapEkle(@RequestBody PersonelHesap yeniHesap){
        return service.hesapEkle(yeniHesap);
    }

    @PutMapping("/guncelle/{idPersonelHesap}")
    public PersonelHesap hesapGuncelle(@PathVariable int idPersonelHesap, @RequestBody PersonelHesap guncelHesap){
        return service.hesapGuncelle(idPersonelHesap, guncelHesap);
    }

    @GetMapping("/hesap")
    public List<String> hesapListele(){
        return service.hesapListele();
    }

    @GetMapping("/filtre/{hesapAdi}")
    public List<PersonelHesap> hesapFiltrele(@PathVariable String hesapAdi){
        return service.hesapfiltrele(hesapAdi);
    }
}
