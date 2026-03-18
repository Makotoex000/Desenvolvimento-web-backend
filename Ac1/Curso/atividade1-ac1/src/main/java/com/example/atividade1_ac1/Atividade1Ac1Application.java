package com.example.atividade1_ac1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.atividade1_ac1.models.Aluno;
import com.example.atividade1_ac1.models.Curso;
import com.example.atividade1_ac1.repositories.AlunoRepository;
import com.example.atividade1_ac1.repositories.CursoRepository;

@SpringBootApplication
public class Atividade1Ac1Application {

	@Bean
	public CommandLineRunner init(
		@Autowired CursoRepository cursoRepository, 
		@Autowired AlunoRepository alunoRepository){
			return args -> {	
				Curso c1 = cursoRepository.inserir(new Curso(null, "Pedreiro", null));
				Curso c2 = cursoRepository.inserir(new Curso(null, "Psicologia", null));
				Aluno a1 = alunoRepository.inserir(new Aluno(null, "serginho", 2024, c2));
				Aluno a2 = alunoRepository.inserir(new Aluno(null, "Cesar", 1996, c1));
				cursoRepository.selecionarTodos().forEach(System.out::println);
				alunoRepository.selecionarTodos().forEach(System.out::println);
			};
		}


	public static void main(String[] args) {
		SpringApplication.run(Atividade1Ac1Application.class, args);
	}

}
