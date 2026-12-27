package org.example.isbasvurutakip.repository;

import org.example.isbasvurutakip.entity.Basvuru;
import org.example.isbasvurutakip.entity.Kullanici;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BasvuruRepository extends JpaRepository<Basvuru, Long> {

    List<Basvuru> findByKullanici(Kullanici kullanici);

    List<Basvuru> findByKullaniciAndDurum(
            Kullanici kullanici,
            String durum
    );

    List<Basvuru> findByKullaniciAndSirketContainingIgnoreCaseOrKullaniciAndPozisyonContainingIgnoreCase(
            Kullanici kullanici1,
            String sirket,
            Kullanici kullanici2,
            String pozisyon
    );

    Optional<Basvuru> findByIdAndKullanici(
            Long id,
            Kullanici kullanici
    );
}