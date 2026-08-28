package com.example.ittakipsistemi.Controller;

import com.example.ittakipsistemi.Entity.SatisGecmisi;
import com.example.ittakipsistemi.Service.SatisGecmisiService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/SatisGecmisi")
public class SatisGecmisiController {

    private final SatisGecmisiService service;

    public SatisGecmisiController(SatisGecmisiService service) {
        this.service = service;
    }

    @GetMapping("/filtre")
    public List<String> filtre(){
        return service.filtre();
    }

    @GetMapping("/liste")
    public List<SatisGecmisi> liste(@RequestParam String malzemeAdi){
        return service.liste(malzemeAdi);
    }

    @GetMapping("/getir")
    public List<SatisGecmisi> satisGecmisiGetir(){
        return service.satisGecmisiGetir();
    }

    @PostMapping("/ekle")
    public SatisGecmisi satisGecmisiEkle(@RequestBody SatisGecmisi yeniSatis){
        return service.satisGecmisiEkle(yeniSatis);
    }

    @DeleteMapping("/sil")
    public void satisGecmisiSil(@RequestParam Integer idSatisGecmisi){
         service.satisGecmisiSil(idSatisGecmisi);
    }

    @PutMapping("/guncelle/{idSatisGecmisi}")
    public SatisGecmisi satisGecmisiGuncelle(@PathVariable Integer idSatisGecmisi , @RequestBody SatisGecmisi guncelSatis){
        return service.satisGecmisiGuncelle(idSatisGecmisi ,guncelSatis);
    }
}
