package com.example.ittakipsistemi.Controller;

import com.example.ittakipsistemi.Entity.Personel;
import com.example.ittakipsistemi.Service.PersonelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Personel")
public class PersonelController {
    private final PersonelService service;

    public PersonelController(PersonelService service) {
        this.service = service;
    }

    @GetMapping("/getir")
    public List<Personel> personelGetir(){
        return service.personelGetir();
    }

    @GetMapping("/ara/{adSoyad}")
    public List<Personel> personelAra(@PathVariable String adSoyad){
        return service.personelAra(adSoyad);
    }

    @DeleteMapping("/sil")
    public void personelSil(@RequestParam int idPersonel){
        service.personelSil(idPersonel);
    }

    @PostMapping("/ekle")
    public Personel personelEkle(@RequestBody Personel yeniPersonel){
        return service.personelEkle(yeniPersonel);
    }

    @PutMapping("/guncelle/{idPersonel}")
    public Personel personelGuncelle(@PathVariable int idPersonel,@RequestBody Personel guncelPersonel){
        return service.personelGuncelle(idPersonel,guncelPersonel);
    }

    @GetMapping("/listele")
    public List<String> departmanlariGetir(){
        return service.departmanlariGetir();
    }

    @GetMapping("/filtrele/{departman}")
    public List<Personel> departmanaGoreGetir(@PathVariable String departman){
        return service.departmanaGoreGetir(departman);
    }
}
