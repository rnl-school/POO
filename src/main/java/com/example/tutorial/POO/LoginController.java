package com.example.tutorial.POO;

import com.example.tutorial.POO.model.Administrador;
import com.example.tutorial.POO.model.UsuarioComum;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String realizarLogin(
            @RequestParam String nome,
            @RequestParam String email,
            @RequestParam String senha,
            @RequestParam String perfil,
            Model model) {

        if (perfil.equals("ADMIN")) {

            Administrador administrador =
                    new Administrador(nome, email, senha);

            model.addAttribute("usuario", administrador);

        } else {

            UsuarioComum usuario =
                    new UsuarioComum(nome, email, senha);

            model.addAttribute("usuario", usuario);
        }

        return "resultado";
    }
}