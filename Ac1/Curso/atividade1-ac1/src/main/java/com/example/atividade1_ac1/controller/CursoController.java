package com.example.atividade1_ac1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.example.atividade1_ac1.models.Curso;
import com.example.atividade1_ac1.repositories.CursoRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;


//Crie a classe CursoController com os métodos: inseir e mostrarTodos.

@RestController
public class CursoController {
    @Autowired
    private CursoRepository cursoRepository;
    

    @PostMapping("/cursos")
    public Curso inserir(@RequestBody Curso curso) {
        return cursoRepository.inserir(curso);
    }
    


    @GetMapping("/cursos")
    public List<Curso> mostrarTodos() {
        return cursoRepository.selecionarTodos();
    }
    
}
