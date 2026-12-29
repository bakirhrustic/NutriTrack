package org.example.nutritrack.service;

import org.example.nutritrack.model.Korisnik;
import org.example.nutritrack.repository.KorisnikRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class KorisnikUserDetailsService implements UserDetailsService {

    private final KorisnikRepository repo;

    public KorisnikUserDetailsService(KorisnikRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        Korisnik korisnik = repo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Korisnik nije pronađen."));

        return User.builder()
                .username(korisnik.getEmail())
                .password(korisnik.getLozinka())
                .authorities("USER")
                .build();
    }
}