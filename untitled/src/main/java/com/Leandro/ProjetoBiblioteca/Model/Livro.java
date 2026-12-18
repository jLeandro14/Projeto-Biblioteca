package com.Leandro.ProjetoBiblioteca.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "livro")
public class Livro {

    @Id
    @GeneretedValue(strategy = GenerationValue.IDENTITY)
    @Column
    private int id;

    @Column
    private String titulo;

    @Column
    private String autor;

    @Column
    private String editora;

    @Column
    private LocalDate dataLancamento;

    public Livro(String titulo, String autor, String editora, LocalDate dataLancamento) {
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.dataLancamento = dataLancamento;
    }

    public Livro(int id ,String titulo, String autor, String editora) {
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.id = id;
    }

    public Livro(){

    }

    public String getTitulo() {
        return titulo;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAutor(){
        return autor;
    }

    public int getId(){
        return id;
    }

    public String getEditora(){
        return editora;
    }

    public LocalDate getDataLancamento(){
        return dataLancamento;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public void setDataLancamento(LocalDate dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", editora='" + editora + '\'' +
                ", dataLancamento=" + dataLancamento +
                '}';
    }
}
