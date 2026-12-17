package com.Leandro.ProjetoBiblioteca;

import com.Leandro.ProjetoBiblioteca.Model.Livro;
import com.Leandro.ProjetoBiblioteca.Service.LivroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LivroController {

  private LivroService livroService;

  public LivroController(LivroService livroService){
    this.livroService = livroService;
  }

  @GetMapping("/livros")
    public List<Livro> listarLivros(){
      return livroService.livros();
  }

  @GetMapping("/livros/{id}")
  public Livro buscarPorId(@PathVariable int id){
    return livroService.buscarId(id);
  }

//  @GetMapping("/livros/{titulo}")
//  public Livro buscarPorTitulo(@PathVariable String palavra){
//    return livroService.buscaPorTitulo(palavra);
//  }

  @PostMapping("/livros")
  public Livro adicionarLivro(@RequestBody Livro livro){
    return livroService.adicionarLivro(livro);
  }

  @DeleteMapping("/livros/{id}")
  public void deletarLivro(@PathVariable int id){
    livroService.removerLivro(id);
  }
  @GetMapping("/livros/buscar/{titulo}")
  public Livro buscarPorTitulo(@PathVariable String titulo){
    return livroService.buscaPorTitulo(titulo);
  }

  @PutMapping("/livros/atualizarLivro/{id}")
  public Livro atualizarLivro (@PathVariable int id, @RequestBody Livro livro){
    return livroService.atualizarLivro(id, livro.getTitulo(), livro.getAutor(), livro.getEditora());
  }
}
