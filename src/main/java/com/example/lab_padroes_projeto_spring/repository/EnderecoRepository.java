package com.example.lab_padroes_projeto_spring.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.lab_padroes_projeto_spring.model.Endereco;



@Repository
public interface EnderecoRepository extends CrudRepository<Endereco, String>{

}
