/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.SpringDemo;

import com.example.domain.Individuo;
import com.example.domain.Individuo2;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author Ramir
 */
@Controller
@Slf4j
public class RestController {

    @GetMapping("/")
    public String comenzar(Model model) {
        String saludo = "Hola desde una variable";

        // 1. Preparamos los datos del ShellSort
        int[] numeros = {12, 34, 54, 2, 3};
        // Opcional: Puedes llamar a ShellShort.ordenarShell(numeros) aquí si el método fuera estático y accesible

        // 2. Agregamos los atributos al modelo para que el HTML los vea
        model.addAttribute("Saludo", saludo);
        model.addAttribute("misNumeros", numeros);

        return "indice";
    }
}
