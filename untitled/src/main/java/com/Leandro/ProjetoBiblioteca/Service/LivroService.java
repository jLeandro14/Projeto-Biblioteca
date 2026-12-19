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

            if (jpaLivro.findByTitulo(livro.getTitulo()).isPresent()){
                throw new ErroValorNaoEncontrado("Titulo já existente");
            }

            return jpaLivro.save(livro);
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

        if (!jpaLivro.existsById(id)) {
            throw new RuntimeException("Livro não encontrado");
        }

        jpaLivro.deleteById(id);

    }

    // BUSCAR LIVRO POR TITULO

    public List<Livro> buscaPorTitulo(String palavra){
       /* Map<Integer, Livro> livro = repositoryLivro.carregar();

            return livro.values().stream().filter(t -> t.getTitulo().toLowerCase()
                 .contains(palavra.toLowerCase().trim()))
                      .collect(Collectors.toList());*/
        //return repositoryLivro.buscarTitulo(palavra);
        return jpaLivro.findByTituloContaining(palavra);

    }

    // LISTAR LIVROS

    public List<Livro> livros(){
        return jpaLivro.findAll();
    }

    public Livro buscarId(int id){
//        var valor = repositoryLivro.buscarPorId(id);
//
//        if (valor == null){
//            throw new ErroValorNaoEncontrado("Id invalido");
//        }
        return jpaLivro.findById(id).orElseThrow(() -> new ErroValorNaoEncontrado("Id nao encontrado")) ;
    }

    public Livro atualizarLivro(int id, Livro livroAtualizado) {
//        Livro livro = repositoryLivro.buscarPorId(id);
//
//        if (livro == null){
//            throw new ErroValorNaoEncontrado("Id invalido");
//        }

        Livro livro = jpaLivro.findById(id).orElseThrow(() -> new ErroValorNaoEncontrado("Verificar cod"));

        livro.setTitulo(livroAtualizado.getTitulo());
        livro.setAutor(livroAtualizado.getAutor());
        livro.setEditora(livroAtualizado.getEditora());
        livro.setDataLancamento(livroAtualizado.getDataLancamento());

        return jpaLivro.save(livro);
    }
}
