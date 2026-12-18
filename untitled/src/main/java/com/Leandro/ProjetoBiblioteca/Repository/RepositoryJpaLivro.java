package com.Leandro.ProjetoBiblioteca.Repository;

import com.Leandro.ProjetoBiblioteca.Model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.expression.spel.ast.OpAnd;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RepositoryJpaLivro extends JpaRepository<Livro, Long> {

    Optional<Livro> findByTitulo(String titulo);

}
