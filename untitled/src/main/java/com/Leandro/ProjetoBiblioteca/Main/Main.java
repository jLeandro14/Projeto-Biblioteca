//package com.Leandro.ProjetoBiblioteca.Main;
//
//import com.Leandro.ProjetoBiblioteca.Api.BuscaCep;
//import com.Leandro.ProjetoBiblioteca.Model.AluguelLivro;
//import com.Leandro.ProjetoBiblioteca.Model.Cliente;
//import com.Leandro.ProjetoBiblioteca.Model.Endereco;
//import com.Leandro.ProjetoBiblioteca.Model.Livro;
//import com.Leandro.ProjetoBiblioteca.Repository.RepositoryLivro;
//import com.Leandro.ProjetoBiblioteca.Service.AluguelService;
//import com.Leandro.ProjetoBiblioteca.Service.ClienteService;
//import com.Leandro.ProjetoBiblioteca.Service.EnderecoService;
//import com.Leandro.ProjetoBiblioteca.Service.LivroService;
//import com.google.gson.internal.GsonTypes;
//
//import java.time.LocalDate;
//import java.util.List;
//
//public class Main {
//    public static void main(String[] args) {
//
//
//            LivroService livroService = new LivroService();
//            Livro livro = new Livro("O Lewdssgrçça7sd4xdxo","Napoleao Hill","Hil", LocalDate.parse("2009-07-29"));
//            livroService.adicionarLivro(livro);
////            System.out.println("oi");
////            System.out.println(livroService.livros());
////
////
//        Endereco endereco = new Endereco("14094236", "Condominio","1900");
//        EnderecoService enderecoService = new EnderecoService();
//        endereco = enderecoService.buscarCep(endereco);
////
//        ClienteService clienteService = new ClienteService();
////        Cliente cliente = new Cliente("Bruna", endereco,"47178988172",LocalDate.parse("2004-09-14"));
////        clienteService.adicionarCliente(cliente);
////        System.out.println(clienteService.listarClientes());
////
//        AluguelService aluguelService = new AluguelService();
////        aluguelService.alugarLivro(cliente,livro,LocalDate.parse("2016-09-25"));
////        System.out.println("rodando");
//
////        System.out.println(aluguelService.listar());
//
////        Livro livro = new Livro();
////        System.out.println(aluguelService.buscarId(1));
////        AluguelLivro aluguelLivro = aluguelService.buscarId(1);
////        System.out.println(aluguelLivro);
//        Livro novoLivro = livroService.buscarId(3);
//
////        aluguelLivro.setIdLivro(novoLivro);
//
////        aluguelService.atualizarAluguel( 1,aluguelLivro);
//        System.out.println(aluguelService.buscarId(1));
////        aluguelService.devolver(1);
////        aluguelService.deletarAluguel(1);
//        System.out.println(aluguelService.listar());
//
//        System.out.println(clienteService.listarClientes());
////        System.out.println(enderecoService.buscaId(1));
//
////        clienteService.atualizarEndereco(1,"14098856","100", "bloco 6 105");
////        System.out.println(enderecoService.buscaId(1));
//
////        System.out.println(livroService.buscaPorTitulo("o"));
//
//
////        System.out.println("-----------------------");
////        Endereco endereco2 = new Endereco("14062249", "585", "casa 14");
//
////        Endereco kk= enderecoService.buscarCep(endereco2);
//
////        Cliente cliente2 = new Cliente("Mariana", endereco2, "50816451842", LocalDate.parse("2007-08-29"));
////        clienteService.adicionarCliente(cliente2);
//
////        System.out.println(kk);
//        aluguelService.listar();
//        aluguelService.devolver(2);
//
//    }
//}
