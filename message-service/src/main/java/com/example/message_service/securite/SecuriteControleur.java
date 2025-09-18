package com.example.message_service.securite;

import com.example.message_service.entity.Personne;
import com.example.message_service.repository.PersonneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping
public class SecuriteControleur {

    @Autowired
    private JwtEncoder jwtEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    PersonneRepository personneRepository;
    @GetMapping(path = "/profil")
    public Authentication profil(Authentication authentication) {
        return authentication;

    }

    @PostMapping("/login")
    public Map<String, String> login(String username, String password) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        // 🔍 Récupérer la personne depuis la base de données

        Personne personne = personneRepository.findByLogin(username)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        Instant instant = Instant.now();
        String scope = authentication.getAuthorities().stream()
                .map(a -> a.getAuthority())
                .collect(Collectors.joining(" "));

        // 🛡️ Créer les claims JWT avec les données utilisateur
        JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
                .issuedAt(instant)
                .expiresAt(instant.plus(30, ChronoUnit.MINUTES))
                .subject(username)
                .claim("scope", scope)
                .claim("idpersonne", personne.getIdpersonne())
                .claim("nom", personne.getNom())
                .claim("prenom", personne.getPrenom())
                .claim("role", personne.getRole())
                .build();

        JwtEncoderParameters params = JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS512).build(), jwtClaimsSet
        );

        String jwt = jwtEncoder.encode(params).getTokenValue();

        return Map.of("access-token", jwt);
    }


}
