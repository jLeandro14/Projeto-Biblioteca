package com.Leandro.ProjetoBiblioteca.Repository;

import com.Leandro.ProjetoBiblioteca.Model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RepositoryJpaCliente extends JpaRepository<Cliente, Integer> {

    Optional<Cliente> findByCpf(String cpf);

    boolean existsByCpf(String cpf);
}
