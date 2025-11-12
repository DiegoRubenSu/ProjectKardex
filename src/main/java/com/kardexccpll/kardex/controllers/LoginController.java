package com.kardexccpll.kardex.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {

    @GetMapping("/loginCCPLL")
    public String mostrarLogin() {
        return "loginCCPLL";
    }

    @PostMapping("/loginCCPLL")
    public String procesarLogin(@RequestParam String usuario,
                                @RequestParam String contraseña,
                                RedirectAttributes redirectAttributes) {
        if ("logistica".equals(usuario) && "123456".equals(contraseña)) {
            redirectAttributes.addFlashAttribute("success", "Bienvenido al Sistema de Inventarios");
            return "redirect:/menu";
        } else {
            redirectAttributes.addFlashAttribute("error", "Usuario o contraseña incorrectos");
            return "loginCCPLL";
        }
    }
}