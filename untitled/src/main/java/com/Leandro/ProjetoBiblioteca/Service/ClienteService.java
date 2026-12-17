package com.Leandro.ProjetoBiblioteca.Service;

import com.Leandro.ProjetoBiblioteca.Exception.ErroDuplicidade;
import com.Leandro.ProjetoBiblioteca.Exception.ErroValorNaoEncontrado;
import com.Leandro.ProjetoBiblioteca.Model.Cliente;
import com.Leandro.ProjetoBiblioteca.Model.Endereco;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryCliente;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryEndereco;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private RepositoryCliente repositoryCliente = new RepositoryCliente();
    private RepositoryEndereco  repositoryEndereco = new RepositoryEndereco();
    private EnderecoService enderecoService = new EnderecoService();

    //  ADICIONAR CLIENTE COM VALIDAÇÃO DE CPF DUPLICADO

    public Cliente adicionarCliente(Cliente cliente){
//        Map<Integer, Cliente> clientes = repositoryCliente.carregar();
//
//        boolean duplicado = clientes.values().stream()
//                .anyMatch(c -> c.getCpf().equalsIgnoreCase(cpf));
//
//    if (duplicado){
//        throw new ErroDuplicidade();
//        }
        boolean existe = repositoryCliente.bucarCpf(cliente.getCpf());
        if (existe) {
            throw new ErroDuplicidade();
        }
//
//    int id = repositoryCliente.gerarID();
//    cliente.setId(id);
//    clientes.put(id, cliente);
        repositoryCliente.salvar(cliente);

        return cliente;
    }

    //  REMOVER CLIENTE A PARTIR DO ID

    public void removerCliente(int id){
        boolean removeu = repositoryCliente.deletar(id);
        if (!removeu){
            throw new ErroValorNaoEncontrado("Id invalido");
        }
    }

    //  LISTAR CLIENTES

    public List<Cliente> listarClientes() {
        return repositoryCliente.listar();
    }

    // ATUALIZAR ENDERECO

    public Cliente atualizarEndereco(int id, String cep, String numero, String complemento){

        Cliente cliente = repositoryCliente.buscarPorId(id);

        if (cliente == null) {
            throw new RuntimeException("Cliente não encontrado.");
        }

        Endereco endereco = cliente.getEndereco();

        Endereco endereco1 = enderecoService.atualizarCep(cep);

        System.out.println(endereco1);

        endereco.setCep(cep);
        endereco.setLogradouro(endereco1.getLogradouro());
        endereco.setBairro(endereco1.getBairro());
        endereco.setLocalidade(endereco1.getLocalidade());
        endereco.setNumero(numero);
        endereco.setComplemento(complemento);
        System.out.println(endereco);

        repositoryEndereco.atualizarEndereco(endereco);

        return cliente;

    }

    public Cliente buscarId(int id){
        Cliente cliente = repositoryCliente.buscarPorId(id);

        if (cliente == null) {
            throw new ErroValorNaoEncontrado("Id inexistente");
        }
        return cliente;
    }

}
