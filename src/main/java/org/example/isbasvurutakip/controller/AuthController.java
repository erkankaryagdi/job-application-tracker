package org.example.isbasvurutakip.controller;

import org.example.isbasvurutakip.entity.Kullanici;
import org.example.isbasvurutakip.service.KullaniciService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final KullaniciService kullaniciService;
    private final AuthenticationManager authenticationManager;

    private final SecurityContextRepository securityContextRepository =
            new HttpSessionSecurityContextRepository();

    public AuthController(
            KullaniciService kullaniciService,
            AuthenticationManager authenticationManager) {

        this.kullaniciService = kullaniciService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public Kullanici kayitOl(
            @RequestParam String email,
            @RequestParam String sifre) {

        return kullaniciService.kayitOl(email, sifre);
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String sifre,
            HttpServletRequest request,
            HttpServletResponse response) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                email,
                                sifre
                        )
                );

        SecurityContext context =
                SecurityContextHolder.createEmptyContext();

        context.setAuthentication(authentication);

        SecurityContextHolder.setContext(context);

        securityContextRepository.saveContext(
                context,
                request,
                response
        );

        return "Giriş başarılı.";
    }

    @GetMapping("/me")
    public String mevcutKullanici(Authentication authentication) {

        if (authentication == null) {
            return "Giriş yapılmamış.";
        }

        return authentication.getName();
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {

        SecurityContextHolder.clearContext();

        if (request.getSession(false) != null) {
            request.getSession(false).invalidate();
        }

        return "Çıkış başarılı.";
    }
}