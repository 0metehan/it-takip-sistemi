package com.example.ittakipsistemi.Controller;

import com.example.ittakipsistemi.Entity.Kamera;
import com.example.ittakipsistemi.Service.KameraService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Kamera")
public class KameraController {

    private final KameraService service;

    public KameraController(KameraService service) {
        this.service = service;
    }

    @GetMapping("/getir")
    public List<Kamera> kameraGetir(){
        return service.kameraGetir();
    }

    @DeleteMapping("/sil/{idKamera}")
    public void kameraSil(@PathVariable int idKamera){
         service.kameraSil(idKamera);
    }

    @PostMapping("/ekle")
    public Kamera kameraEkle(@RequestBody Kamera yeniKamera){
        return service.kameraEkle(yeniKamera);
    }

    @PutMapping("/guncelle/{idKamera}")
    public Kamera kameraGuncelle(@PathVariable int idKamera , @RequestBody Kamera guncelKamera){
        return service.kameraGuncelle(idKamera , guncelKamera);
    }

    @GetMapping("/filtrele")
    public List<Kamera> kameraFiltrele(@RequestParam String arama){
        return service.kameraFiltrele(arama);
    }

    @GetMapping("/durum/{kameraDurum}")
    public List<Kamera> kameraDurumGetir(@PathVariable String kameraDurum){
        return service.kameraDurumGetir(kameraDurum);
    }


}
