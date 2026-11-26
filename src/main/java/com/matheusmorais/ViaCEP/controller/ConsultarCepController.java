package com.matheusmorais.ViaCEP.controller;

import com.matheusmorais.ViaCEP.dto.EnderecoDTO;
import com.matheusmorais.ViaCEP.service.ConsultaCepService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConsultarCepController {


    private final ConsultaCepService consultaCepService;

    public ConsultarCepController(ConsultaCepService consultaCepService) {
        this.consultaCepService = consultaCepService;
    }


    @GetMapping("/ceps/{cep}")
    public EnderecoDTO consultarcep(@PathVariable String cep){
        return consultaCepService.getEndereco(cep);
    }



}



