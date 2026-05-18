// CadastroController.java
package com.github.leo_morikio.springmural2026.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CadastroController {

    @GetMapping("/cadastro")
    public String showCadastro() {
        return "cadastro";
    }
}