package com.Leandro.ProjetoBiblioteca.Service;

import com.Leandro.ProjetoBiblioteca.Api.BuscaCep;
import com.Leandro.ProjetoBiblioteca.Exception.ErroDuplicidade;
import com.Leandro.ProjetoBiblioteca.Exception.ErroValorNaoEncontrado;
import com.Leandro.ProjetoBiblioteca.Model.Endereco;
//import com.Leandro.ProjetoBiblioteca.Repository.RepositoryEndereco;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryJpaEndereco;

public class EnderecoService {

    private final RepositoryJpaEndereco jpaEndereco;
    private final BuscaCep buscaCep;
    private Endereco endereco;
//    public static final RepositoryEndereco repositoryEndereco = new RepositoryEndereco();

    public EnderecoService(RepositoryJpaEndereco jpaEndereco, BuscaCep buscaCep, Endereco endereco) {
        this.jpaEndereco = jpaEndereco;
        this.buscaCep = buscaCep;
        this.endereco = endereco;
    }

    public Endereco buscarCep(Endereco endereco){

        if (endereco.getCep() == null){
            throw new ErroValorNaoEncontrado("Cep inválido.");
        }

        if (jpaEndereco.existsByCep(endereco.getCep())){
            throw new ErroDuplicidade();
        }

        Endereco enderecoApi = buscaCep.bucarCep(endereco.getCep());

        if (enderecoApi == null){
            throw new ErroValorNaoEncontrado("Cep não encontrado.");
        }

        enderecoApi.setNumero(endereco.getNumero());
        enderecoApi.setComplemento(endereco.getComplemento());
//        System.out.println(enderecoApi);


//        System.out.println(enderecoApi.getLocalidade());
//        System.out.println(enderecoApi.getLogradouro());
        return jpaEndereco.save(enderecoApi);

    }

    public Endereco buscaId(int id){
     return jpaEndereco.findById(id).orElseThrow(() -> new ErroValorNaoEncontrado("Verificar Id"));
    }

    public Endereco atualizarCep(String cep){
        endereco = new Endereco(cep, null, null);

        return buscaCep.bucarCep(endereco.getCep());
    }

    public Endereco atualizarEndereco(Endereco endereco){
        return jpaEndereco.save(endereco);
    }
}
