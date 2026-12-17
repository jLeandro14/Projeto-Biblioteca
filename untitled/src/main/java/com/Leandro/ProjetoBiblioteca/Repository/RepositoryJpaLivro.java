package com.Leandro.ProjetoBiblioteca.Repository;

import com.Leandro.ProjetoBiblioteca.Model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryJpaLivro extends JpaRepository<Livro, Long> {
}
