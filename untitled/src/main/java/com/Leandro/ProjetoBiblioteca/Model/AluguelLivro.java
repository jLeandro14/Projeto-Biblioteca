package com.Leandro.ProjetoBiblioteca.Model;

import com.Leandro.ProjetoBiblioteca.Exception.ErroValorNaoEncontrado;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class AluguelLivro {

    private int id;
    private Cliente idCliente;
    private Livro idLivro;
    private LocalDate dataAluguel;
    private LocalDate dataDevolucao;

    private static final int prazoAluguel = 5;
    private static final double multaAtrazoDia = 3.5;

    public AluguelLivro(Cliente idCliente, Livro idLivro, LocalDate dataAluguel) {
        this.idCliente = idCliente;
        this.idLivro = idLivro;
        this.dataAluguel = dataAluguel;
    }

    public AluguelLivro() {
    }

    public void devolver (){
        if (dataDevolucao != null){
            throw new ErroValorNaoEncontrado("Erro! Aluguel já encerrado");
        }
        dataDevolucao = LocalDate.now();
    }

    public Boolean statusAluguel() {

        if (dataDevolucao == null) {
            System.out.println("Status: Aluguel ativo");

            int diasAlugados = (int) ChronoUnit.DAYS.between(dataAluguel, LocalDate.now());
            System.out.println("Dias alugados até agora: " + diasAlugados);
            return true;
        } else {
            System.out.println("Status: Aluguel finalizado");

            int diasAlugados = (int) ChronoUnit.DAYS.between(dataAluguel, dataDevolucao);
            System.out.println("Dias totais alugados: " + diasAlugados);
            return false;
        }
    }

    public Boolean estaAtivo(int id) {

        if (dataDevolucao == null) {
            return true;
        } else {
            return false;
        }
    }

    public void calcularMulta(){

        int diasAlugados = (int) ChronoUnit.DAYS.between(dataAluguel, dataDevolucao);
        if (diasAlugados > prazoAluguel){
            double multa = multaAtrazoDia * (diasAlugados - prazoAluguel);

            System.out.println("Valor da multa: R$"+ multa);

        } else {
            System.out.println("Aluguel não consta multa.");
        }
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIdLivro(Livro idLivro) {
        this.idLivro = idLivro;
    }

    public int getId() {
        return id;
    }

    public Cliente getIdCliente() {
        return idCliente;
    }

    public Livro getIdLivro() {
        return idLivro;
    }

    public LocalDate getDataAluguel() {
        return dataAluguel;
    }

    public LocalDate dataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    @Override
    public String toString() {
        return "AluguelLivro{" +
                "id=" + id +
                ", idCliente=" + idCliente +
                ", idLivro=" + idLivro +
                ", dataAluguel=" + dataAluguel +
                ", dataDevolucao=" + dataDevolucao +
                '}';
    }
}