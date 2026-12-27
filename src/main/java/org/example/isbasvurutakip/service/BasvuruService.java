package org.example.isbasvurutakip.service;

import org.example.isbasvurutakip.entity.Basvuru;
import org.example.isbasvurutakip.entity.Kullanici;
import org.example.isbasvurutakip.repository.BasvuruRepository;
import org.example.isbasvurutakip.repository.KullaniciRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BasvuruService {

    private final BasvuruRepository basvuruRepository;
    private final KullaniciRepository kullaniciRepository;

    public BasvuruService(
            BasvuruRepository basvuruRepository,
            KullaniciRepository kullaniciRepository) {

        this.basvuruRepository = basvuruRepository;
        this.kullaniciRepository = kullaniciRepository;
    }

    private Kullanici kullaniciGetir(String email) {
        return kullaniciRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı."));
    }

    public List<Basvuru> tumBasvurulariGetir(String email) {
        Kullanici kullanici = kullaniciGetir(email);
        return basvuruRepository.findByKullanici(kullanici);
    }

    public Basvuru basvuruKaydet(Basvuru basvuru, String email) {
        Kullanici kullanici = kullaniciGetir(email);

        basvuru.setKullanici(kullanici);

        return basvuruRepository.save(basvuru);
    }

    public Optional<Basvuru> idIleGetir(Long id, String email) {
        Kullanici kullanici = kullaniciGetir(email);

        return basvuruRepository.findByIdAndKullanici(id, kullanici);
    }

    public void basvuruSil(Long id, String email) {
        Kullanici kullanici = kullaniciGetir(email);

        Basvuru basvuru = basvuruRepository
                .findByIdAndKullanici(id, kullanici)
                .orElseThrow(() ->
                        new RuntimeException("Başvuru bulunamadı."));

        basvuruRepository.delete(basvuru);
    }

    public Basvuru basvuruGuncelle(
            Long id,
            Basvuru yeniBasvuru,
            String email) {

        Kullanici kullanici = kullaniciGetir(email);

        Basvuru mevcut = basvuruRepository
                .findByIdAndKullanici(id, kullanici)
                .orElseThrow(() ->
                        new RuntimeException("Başvuru bulunamadı."));

        mevcut.setSirket(yeniBasvuru.getSirket());
        mevcut.setPozisyon(yeniBasvuru.getPozisyon());
        mevcut.setDurum(yeniBasvuru.getDurum());
        mevcut.setBasvuruTarihi(yeniBasvuru.getBasvuruTarihi());

        return basvuruRepository.save(mevcut);
    }

    public List<Basvuru> durumunaGoreGetir(
            String durum,
            String email) {

        Kullanici kullanici = kullaniciGetir(email);

        return basvuruRepository.findByKullaniciAndDurum(
                kullanici,
                durum
        );
    }

    public List<Basvuru> aramaYap(
            String arama,
            String email) {

        Kullanici kullanici = kullaniciGetir(email);

        return basvuruRepository
                .findByKullaniciAndSirketContainingIgnoreCaseOrKullaniciAndPozisyonContainingIgnoreCase(
                        kullanici,
                        arama,
                        kullanici,
                        arama
                );
    }
}