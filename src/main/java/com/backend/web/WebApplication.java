package com.backend.web;

import com.backend.web.model.Diretor;
import com.backend.web.model.Filme;
import com.backend.web.repository.DiretorRepository;
import com.backend.web.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class WebApplication {
	@Bean
	public CommandLineRunner init(@Autowired DiretorRepository diretorRepository, @Autowired FilmeRepository filmeRepository) {
		return args -> {
			var f1 =filmeRepository.save(
					new Filme("Senhor dos Anéis",3));
			var f2 =filmeRepository.save(
					new Filme("Star Wars",5));
			var f3 =filmeRepository.save(
					new Filme("Toy Story",2));
			var d1 =diretorRepository.save(
					new Diretor(List.of(f1,f2),"Arthur Angle"));
			var d2 =diretorRepository.save(
					new Diretor(List.of(f3),"Arthur Silverio"));

			filmeRepository.save(new Filme(f1,d1));
			filmeRepository.save(new Filme(f2,d1));
			filmeRepository.save(new Filme(f3,d2));

			System.out.println("============== Filmes Maior Que ================");

			List<Filme> listFilmesDuracaoMaiorQue = filmeRepository.findByDuracaoGreaterThan(2);
			listFilmesDuracaoMaiorQue.forEach(System.out::println);

			System.out.println("============== Filmes Menor Igual Que ================");

			List<Filme> listFilmesMenorQue = filmeRepository.findByDuracaoLessThanEqual(2);
			listFilmesMenorQue.forEach(System.out::println);

			System.out.println("============== Filmes Titulo Contem ================");

			List<Filme> listFilmesTem = filmeRepository.findByTituloContaining("Wars");
			listFilmesTem.forEach(System.out::println);

			System.out.println("============== Diretor Comeca Com ================");

			List<Diretor> listDiretorComecaCom = diretorRepository.findByNomeStartingWith("Arthur");
			listDiretorComecaCom.forEach(System.out::println);

			System.out.println("============== Diretor By ID ================");

			Diretor diretorById = diretorRepository.findById(2L).orElseThrow();
			System.out.println(diretorById);;

		};
	}

	public static void main(String[] args) {
		SpringApplication.run(WebApplication.class, args);
	}

}
