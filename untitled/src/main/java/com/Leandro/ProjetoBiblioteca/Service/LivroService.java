package com.Leandro.ProjetoBiblioteca.Service;

import com.Leandro.ProjetoBiblioteca.Exception.ErroValorNaoEncontrado;
import com.Leandro.ProjetoBiblioteca.Model.Livro;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryJpaLivro;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryLivro;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final RepositoryJpaLivro jpaLivro;
    private final RepositoryLivro repositoryLivro;

    public LivroService(RepositoryJpaLivro jpaLivro, RepositoryLivro repositoryLivro) {
        this.jpaLivro = jpaLivro;
        this.repositoryLivro = repositoryLivro;
    }

    //  METODO PARA CRIAR

        public Livro adicionarLivro(Livro livro){
            //Map<Integer, Livro> livros = repositoryLivro.carregar();

            //Boolean duplicado = livros.values().stream().
              //      anyMatch(t -> t.getTitulo().equalsIgnoreCase(titulo));

            /*if (duplicado){
                throw new ErroDuplicidade();
            }

            Livro livro = new Livro(titulo, autor, editora, dataLancamento);

            int id = repositoryLivro.gerarId();
            livros.put(id, livro);
            livro.setId(id);
            repositoryLivro.salvar(livros);
    */

            //verifica titulo
            Livro duplicado = repositoryLivro.buscarTitulo(livro.getTitulo());

            if (duplicado != null){
                throw new ErroValorNaoEncontrado("dddd");
            }

            repositoryLivro.salvar(livro);
            return livro;
        }

    // METODO PARA REMOVER LIVRO

    public void removerLivro(int id){
       // Map<Integer, Livro> livro = repositoryLivro.carregar();

       /* if (livro.remove(id) != null){
            repositoryLivro.salvar(livro);
            System.out.println("Livro removido com sucesso");
        } else {
            throw new ErroValorNaoEncontrado("Livro não encontrado");
        }*/

        Livro existe = repositoryLivro.buscarPorId(id);

        if (existe == null){
            throw new ErroValorNaoEncontrado("Por favor, verifique o id");
        }

    }

    // BUSCAR LIVRO POR TITULO

    public Livro buscaPorTitulo(String palavra){
       /* Map<Integer, Livro> livro = repositoryLivro.carregar();

            return livro.values().stream().filter(t -> t.getTitulo().toLowerCase()
                 .contains(palavra.toLowerCase().trim()))
                      .collect(Collectors.toList());*/
        return repositoryLivro.buscarTitulo(palavra);

    }

    // LISTAR LIVROS

    public List<Livro> livros(){
        return jpaLivro.findAll();
    }

    public Livro buscarId(int id){
        var valor = repositoryLivro.buscarPorId(id);

        if (valor == null){
            throw new ErroValorNaoEncontrado("Id invalido");
        }
        return valor;
    }

    public Livro atualizarLivro(int id, String titulo, String autor, String editora){
        Livro livro = repositoryLivro.buscarPorId(id);

        if (livro == null){
            throw new ErroValorNaoEncontrado("Id invalido");
        }

        livro.setTitulo(titulo);
        livro.setAutor(autor);
        livro.setEditora(editora);

        repositoryLivro.atualizarLivro(livro);
        return livro;
    }
}
