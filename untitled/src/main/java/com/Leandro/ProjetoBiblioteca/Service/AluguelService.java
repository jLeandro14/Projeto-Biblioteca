package com.Leandro.ProjetoBiblioteca.Service;

import com.Leandro.ProjetoBiblioteca.Exception.ErroValorNaoEncontrado;
import com.Leandro.ProjetoBiblioteca.Model.AluguelLivro;
import com.Leandro.ProjetoBiblioteca.Model.Cliente;
import com.Leandro.ProjetoBiblioteca.Model.Livro;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryAluguelLivro;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryCliente;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryLivro;

import java.time.LocalDate;
import java.util.List;

public class AluguelService {

    public static final RepositoryAluguelLivro repositoryAluguel = new RepositoryAluguelLivro();
    public static final RepositoryLivro repositoryLivro = new RepositoryLivro();
    public static final RepositoryCliente repositoryCliente = new RepositoryCliente();

    //ALUGUEL DE LIVRO, METODO PARA ADICIONAR ALUGUEL

        public AluguelLivro alugarLivro (Cliente idCliente, Livro idLivro, LocalDate dataAluguel){

            AluguelLivro aluguelLivro = new AluguelLivro(idCliente, idLivro, dataAluguel);

            repositoryAluguel.salvar(aluguelLivro);
            return aluguelLivro;
        }

    // DEVOLVER LIVRO

    public void devolver(int id) {
//        Map<Integer, AluguelLivro> alugueis = repositoryAluguel.carregar();
//
//        AluguelLivro aluguel = alugueis.get(id);
//
//        if (aluguel != null && aluguel.estaAtivo()) {
//            aluguel.devolver();
//        } else {
//            throw new ErroValorNaoEncontrado("Id inválido");
//        }
//        repositoryAluguel.salvar(alugueis);

        AluguelLivro aluguelLivro = repositoryAluguel.buscarPorId(id);

        if (aluguelLivro != null && aluguelLivro.estaAtivo(id)){
            aluguelLivro.devolver();
        } else {
            throw new ErroValorNaoEncontrado("Erro: verifique aluguel");
        }
        repositoryAluguel.devolver(aluguelLivro);
        repositoryAluguel.salvar(aluguelLivro);
    }

    // STATUS DO ALUGUEL

    public boolean statusAluguel(int id){

        try {

        AluguelLivro aluguel = repositoryAluguel.buscarPorId(id);

        if (aluguel == null){
            throw new ErroValorNaoEncontrado("Id inválido");
        }

        aluguel.statusAluguel();
        return aluguel.statusAluguel();
        } catch (ErroValorNaoEncontrado e){
            throw new ErroValorNaoEncontrado("Erro");
        }
    }

    // EXCLUIR ALUGUEL

    public void deletarAluguel(int id){

        AluguelLivro aluguel = repositoryAluguel.buscarPorId(id);

        if (aluguel != null)
        repositoryAluguel.deletar(id);

    }

    // EDITAR LIVRO DO ALUGUEL

    public void atualizarAluguel(int id, AluguelLivro aluguelLivro){
            repositoryAluguel.buscarPorId(id);
        repositoryAluguel.atulizarAluguel(aluguelLivro);
    }

    public AluguelLivro buscarId(int id){
        return repositoryAluguel.buscarPorId(id);
    }

    // LISTAR ALUGUEIS

    public List<AluguelLivro> listar(){
        return repositoryAluguel.listar();
    }


}
