package com.example.ittakipsistemi.Controller;

import com.example.ittakipsistemi.Entity.Zimmet;
import com.example.ittakipsistemi.Service.ZimmetService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Zimmet")
public class ZimmetController {
    private final ZimmetService service;

    public ZimmetController(ZimmetService service) {
        this.service = service;
    }

    @GetMapping("/getir")
    public List<Zimmet> zimmetGetir(){
        return service.zimmetGetir();
    }

    @GetMapping("/ara/{adSoyad}")
    public List<Zimmet> personelAra(@PathVariable String adSoyad){
        return service.personelAra(adSoyad);
    }

    @DeleteMapping("/sil")
    public void personelSil(@RequestParam int idZimmet){
        service.personelSil(idZimmet);
    }

    @PostMapping("/ekle")
    public Zimmet zimmetEkle(@RequestBody Zimmet yeniZimmet){
        return service.zimmetEkle(yeniZimmet);
    }

    @PutMapping("/guncelle/{idZimmet}")
    public Zimmet zimmetGuncelle(@PathVariable int idZimmet , @RequestBody Zimmet guncelZimmet){
        return service.zimmetGuncelle(idZimmet ,guncelZimmet);
    }

    @GetMapping("/cihazTuru")
    public List<String> cihazTuruListele(){
        return service.cihazTuruListele();
    }

    @GetMapping("/filtre/{cihazTuru}")
    public List<Zimmet> cihazTuruFiltrele(@PathVariable String cihazTuru){
        return service.cihazTuruFiltrele(cihazTuru);
    }
}