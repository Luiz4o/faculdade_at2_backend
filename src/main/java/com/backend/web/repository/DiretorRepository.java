package com.backend.web.repository;

import com.backend.web.model.Diretor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DiretorRepository extends JpaRepository<Diretor,Long> {
    List<Diretor> findByNomeStartingWith(String nome);

    @Query("select d from Diretor d left join Filme f on f.diretor = d where d.id = :id")
    Optional<Diretor> findById(@Param("id") Long id);

}
