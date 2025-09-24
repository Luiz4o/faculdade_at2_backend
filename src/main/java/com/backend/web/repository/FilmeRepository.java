package com.backend.web.repository;

import com.backend.web.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FilmeRepository extends JpaRepository<Filme,Long> {

    List<Filme> findByDuracaoGreaterThan(int duracao);

    List<Filme> findByDuracaoLessThanEqual(int duracao);

    List<Filme> findByTituloContaining(String titulo);
}
