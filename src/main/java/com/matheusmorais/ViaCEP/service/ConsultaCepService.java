package com.matheusmorais.ViaCEP.service;

import com.matheusmorais.ViaCEP.dto.EnderecoDTO;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;


@Service
public class ConsultaCepService {
    private final RestClient client = RestClient.create();


    public EnderecoDTO getEndereco(String cep) {
     EnderecoDTO endereco = client.get()
            .uri("https://viacep.com.br/ws/"+cep+"/json/")
            .retrieve()
            .body(EnderecoDTO.class);
        if (Boolean.TRUE.equals(endereco.erro())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "CEP não encontrado"
            );
        }

     return endereco;

    }



}
