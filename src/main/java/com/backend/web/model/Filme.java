package com.backend.web.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Filme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String titulo;
    private int duracao;
    @ManyToOne
    @JoinColumn(name = "diretor_id")
    @JsonIgnore
    private Diretor diretor;

    public Filme(String titulo, int duracao) {
        this.titulo = titulo;
        this.duracao = duracao;
    }

    public Filme(Filme f, Diretor diretor) {
        this.duracao = f.getDuracao();
        this.titulo = f.getTitulo();
        this.id = f.getId();
        this.diretor = diretor;
    }

    @Override
    public String toString() {
        return "Filme{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", duracao=" + duracao +
                '}';
    }
}
