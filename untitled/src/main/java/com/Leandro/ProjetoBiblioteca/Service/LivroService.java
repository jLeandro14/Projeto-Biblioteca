package com.Leandro.ProjetoBiblioteca.Service;

import com.Leandro.ProjetoBiblioteca.Exception.ErroValorNaoEncontrado;
import com.Leandro.ProjetoBiblioteca.Model.Livro;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryJpaLivro;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryLivro;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
            Optional<Livro> livroDuplicado = jpaLivro.findByTitulo(livro.getTitulo());

            if (livroDuplicado != null){
                throw new ErroValorNaoEncontrado("Titulo já existente");
            }

            jpaLivro.save(livro);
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

        if (!jpaLivro.existsById((long) id)) {
            throw new RuntimeException("Livro não encontrado");
        }

        jpaLivro.deleteById((long) id);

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
