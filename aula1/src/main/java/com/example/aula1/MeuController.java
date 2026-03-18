package com.example.aula1;

import org.springframework.web.bind.annotation.RestController;

import com.example.aula1.models.NumeroDTO;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api")
public class MeuController {
    @GetMapping("")
    public String getOlaMundo() {
        return "Olá mundo!";
    }

    @GetMapping("calcular-dobro")
    public double getCalcularDobro(
            @RequestParam("n") double numero) {
        return numero * 2;
    }

    @GetMapping("maior-numero")
    public double getMaiorNumero(
            @RequestParam double n1, @RequestParam double n2) {
        return n1 > n2 ? n1 : n2;
    }

    @GetMapping("calcular-triplo/{numero}")
    public double getCalcularTriplo(@PathVariable double numero) {
        return numero * 3;
    }

    @GetMapping("hora-atual")
    public String getHoraAtual() {
        return java.time.LocalTime.now().toString();
    }

    @PostMapping("somar")
    public Double postSomar(@RequestBody NumeroDTO numeros) {
        return numeros.getNumero1() + numeros.getNumero2();
    }

}
