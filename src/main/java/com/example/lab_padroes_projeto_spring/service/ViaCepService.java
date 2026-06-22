package com.example.lab_padroes_projeto_spring.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.example.lab_padroes_projeto_spring.model.Endereco;

@FeignClient(name = "viacep" ,url = "https://viacep.com.br/ws")
@Service
public interface ViaCepService {

	@GetMapping( "/{cep}/json/")
	Endereco consultarCep(@PathVariable("cep") String cep); 
}
