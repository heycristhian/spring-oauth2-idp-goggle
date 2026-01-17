package br.com.heycristhian.oauth2.controller;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping("/api")
public class OAuth2Controller {

    @GetMapping("/public")
    public String publicApi() {
        return "This is a public API";
    }

    @GetMapping("/private")
    public String privateApi(OAuth2AuthenticationToken token) {
        String name = Objects.requireNonNull(token.getPrincipal()).getAttribute("name");
        String email = Objects.requireNonNull(token.getPrincipal()).getAttribute("email");

        return String.format("Welcome %s. You are now logged in with e-mail '%s'", name, email);
    }
}
