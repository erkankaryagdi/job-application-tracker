package org.example.isbasvurutakip.controller;

import org.example.isbasvurutakip.entity.Basvuru;
import org.example.isbasvurutakip.service.BasvuruService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/api/basvurular")
public class BasvuruController {

    private final BasvuruService basvuruService;

    public BasvuruController(BasvuruService basvuruService) {
        this.basvuruService = basvuruService;
    }

    @GetMapping
    public List<Basvuru> basvurulariGetir(
            @RequestParam(required = false) String durum,
            @RequestParam(required = false) String arama,
            Authentication authentication) {

        String email = authentication.getName();

        if (arama != null && !arama.isBlank()) {
            return basvuruService.aramaYap(arama, email);
        }

        if (durum != null && !durum.isBlank()) {
            return basvuruService.durumunaGoreGetir(durum, email);
        }

        return basvuruService.tumBasvurulariGetir(email);
    }

    @PostMapping
    public Basvuru basvuruEkle(
            @Valid @RequestBody Basvuru basvuru,
            Authentication authentication) {

        String email = authentication.getName();

        return basvuruService.basvuruKaydet(basvuru, email);
    }

    @GetMapping("/{id}")
    public Basvuru idIleGetir(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        return basvuruService.idIleGetir(id, email).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void idIleSil(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        basvuruService.basvuruSil(id, email);
    }

    @PutMapping("/{id}")
    public Basvuru basvuruGuncelle(
            @PathVariable Long id,
            @RequestBody Basvuru basvuru,
            Authentication authentication) {

        String email = authentication.getName();

        return basvuruService.basvuruGuncelle(
                id,
                basvuru,
                email
        );
    }
}