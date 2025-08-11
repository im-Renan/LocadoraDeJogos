package org.locadora.service;

import jakarta.persistence.EntityManager;
import org.locadora.modelo.Cliente;
import org.locadora.repositorio.ClienteRepository;

/**
 * Serviço responsável pela lógica de negócio relacionada à entidade {@link Cliente}.
 */
public class ClienteService {

    /**
     * Gerenciador de entidades JPA para comunicação com o banco de dados.
     */
    private final EntityManager e1;

    /**
     * Repositório para operações de persistência com Cliente.
     */
    private final ClienteRepository clienteR;

    /**
     * Construtor que recebe o EntityManager e inicializa o repositório de Cliente.
     *
     * @param e1 o EntityManager usado para operações de persistência
     */
    public ClienteService(EntityManager e1) {
        this.e1 = e1;
        this.clienteR = new ClienteRepository(e1);
    }

    /**
     * Cria e salva um novo cliente com os dados fornecidos.
     * Inicia e finaliza a transação para persistência no banco.
     *
     * @param nome nome do cliente
     * @param email email do cliente
     * @param telefone telefone do cliente
     * @param senha senha do cliente
     * @return o cliente recém-criado e persistido
     */
    public Cliente salvar(String nome, String email, String telefone, String senha) {

        e1.getTransaction().begin();

        Cliente novoCliente = new Cliente();
        novoCliente.setNome(nome);
        novoCliente.setEmail(email);
        novoCliente.setTelefone(telefone);
        novoCliente.setSenha(senha);

        clienteR.salva(novoCliente);

        e1.getTransaction().commit();
        return novoCliente;
    }
}
