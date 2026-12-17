package com.Leandro.ProjetoBiblioteca.Service;

import com.Leandro.ProjetoBiblioteca.Api.BuscaCep;
import com.Leandro.ProjetoBiblioteca.Exception.ErroValorNaoEncontrado;
import com.Leandro.ProjetoBiblioteca.Model.Endereco;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryEndereco;

public class EnderecoService {

    private static final BuscaCep buscaCep = new BuscaCep();
    public static final RepositoryEndereco repositoryEndereco = new RepositoryEndereco();

    public Endereco buscarCep(Endereco endereco){

        if (endereco.getCep() == null){
            throw new ErroValorNaoEncontrado("Cep inválido.");
        }

        Endereco enderecoApi = buscaCep.bucarCep(endereco.getCep());

        enderecoApi.setNumero(endereco.getNumero());
        enderecoApi.setComplemento(endereco.getComplemento());
        System.out.println(enderecoApi);


        System.out.println(enderecoApi.getLocalidade());
        System.out.println(enderecoApi.getLogradouro());
        repositoryEndereco.salvar(enderecoApi);
        return enderecoApi;

    }

    public Endereco buscaId(int id){
     return repositoryEndereco.buscarPorId(String.valueOf(id));
    }

    public Endereco atualizarCep(String cep){
        Endereco endereco = new Endereco(cep,null,null);

        return buscaCep.bucarCep(endereco.getCep());
    }
}
