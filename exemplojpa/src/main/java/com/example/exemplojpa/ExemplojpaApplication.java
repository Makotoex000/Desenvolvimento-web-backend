package com.example.exemplojpa;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.exemplojpa.models.Categoria;
import com.example.exemplojpa.models.Produto;
import com.example.exemplojpa.models.Professor;
import com.example.exemplojpa.models.Titulacao;
import com.example.exemplojpa.repositories.CategoriaRepository;
import com.example.exemplojpa.repositories.ProdutoRepository;
import com.example.exemplojpa.repositories.ProfessorRepository;
import com.example.exemplojpa.repositories.TitulacaoRepository;

@SpringBootApplication
public class ExemplojpaApplication {

	@Bean
	public CommandLineRunner init(
			@Autowired ProfessorRepository professorRepository,
			@Autowired TitulacaoRepository titulacaoRepository,
			@Autowired ProdutoRepository produtoRepository,
			@Autowired CategoriaRepository categoriaRepository) {
		return args -> {
			Titulacao t1 = titulacaoRepository.salvar(
					new Titulacao(null, "Doutor"));

			professorRepository.salvar(
					new Professor(null, "Rafael Moreno", t1));

			List<Professor> listaProfessores = professorRepository.listar();
			listaProfessores.forEach(System.out::println);

			Categoria c1 = categoriaRepository.salvar(new Categoria(
				null, "Limpeza" , "Produtos de Limpeza"));
			Categoria c2 = categoriaRepository.salvar(new Categoria(
				null, "Comidas" , "Alimentos em geral"));

				produtoRepository.salvar(
					new Produto(null, "Carne", 50.00, 10, c2));
				produtoRepository.salvar(
					new Produto(null, "Arroz", 10.00, 50, c2));
				produtoRepository.salvar(
					new Produto(null, "Lasanha", 5.00, 30, c2 ));
				produtoRepository.salvar(
					new Produto(null, "Desinfetante", 15.00, 5, c1));
				produtoRepository.salvar(
					new Produto(null, "Detergente", 5.00, 40, c1));
				produtoRepository.salvar(
					new Produto(null, "Limpa Vidros", 4.00, 45, c1));
				

		};
	}

	public static void main(String[] args) {
		SpringApplication.run(ExemplojpaApplication.class, args);
	}

}
