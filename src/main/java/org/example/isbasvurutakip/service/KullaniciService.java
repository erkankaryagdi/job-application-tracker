package org.example.isbasvurutakip.service;

import org.example.isbasvurutakip.entity.Kullanici;
import org.example.isbasvurutakip.repository.KullaniciRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class KullaniciService {

    private final KullaniciRepository kullaniciRepository;
    private final PasswordEncoder passwordEncoder;

    public KullaniciService(
            KullaniciRepository kullaniciRepository,
            PasswordEncoder passwordEncoder) {

        this.kullaniciRepository = kullaniciRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Kullanici kayitOl(String email, String sifre) {

        if (kullaniciRepository.existsByEmail(email)) {
            throw new RuntimeException("Bu e-posta zaten kayıtlı.");
        }

        Kullanici kullanici = new Kullanici();

        kullanici.setEmail(email);

        // Şifreyi veritabanına düz olarak kaydetmiyoruz.
        kullanici.setSifre(passwordEncoder.encode(sifre));

        return kullaniciRepository.save(kullanici);
    }
}