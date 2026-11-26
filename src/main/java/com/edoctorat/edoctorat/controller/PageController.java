package com.edoctorat.edoctorat.controller;

import com.edoctorat.edoctorat.modele.AuthUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.util.HtmlUtils;

@Controller
public class PageController {

    @GetMapping({"/", "/home"})
    public String home() {
        return "forward:/index.html";
    }

    @GetMapping(value = "/hello", produces = "text/html;charset=UTF-8")
    @ResponseBody
    public String hello(Authentication authentication) {
        String name = authentication.getName();
        String message = "";
        if (authentication.getPrincipal() instanceof AuthUser user) {
            message = user.getMessage() == null ? "" : user.getMessage();
        } else if (authentication.getPrincipal() instanceof OidcUser googleUser) {
            name = googleUser.getFullName() == null ? "Compte Google" : googleUser.getFullName();
        }
        return """
            <!DOCTYPE html>
            <html lang="fr">
            <head><meta charset="UTF-8"><title>eDoctorat</title></head>
            <body>
                <h1>Bonjour %s</h1>
                <p>%s</p>
                <p><a href="/admin">Administration</a></p>
                <p><a href="/logout">Déconnexion</a></p>
            </body>
            </html>
            """.formatted(HtmlUtils.htmlEscape(name), HtmlUtils.htmlEscape(message));
    }

    @GetMapping(value = "/admin", produces = "text/plain;charset=UTF-8")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseBody
    public String admin() {
        return "Espace d’administration eDoctorat";
    }
}
