package com.example.imc_calculo.controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping
public class CalcularImc {

    @GetMapping("/calculo")
    public ResponseEntity<Integer> calcular(@RequestParam int peso, @RequestParam int altura){
            return ResponseEntity.ok(peso / altura * 2);
    }
}
