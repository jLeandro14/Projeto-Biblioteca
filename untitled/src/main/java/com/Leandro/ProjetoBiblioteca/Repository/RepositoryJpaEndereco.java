package com.Leandro.ProjetoBiblioteca.Repository;

import com.Leandro.ProjetoBiblioteca.Model.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryJpaEndereco extends JpaRepository<Endereco, Integer> {

    boolean existsByCep(String cep);

}
