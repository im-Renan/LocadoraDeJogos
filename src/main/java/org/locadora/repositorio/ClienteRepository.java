package org.locadora.repositorio;

import jakarta.persistence.EntityManager;
import org.locadora.modelo.Cliente;

/**
 * Repositório para gerenciamento de operações com a entidade Cliente.
 * Utiliza um EntityManager para interagir com o banco de dados e um DAO genérico para operações comuns.
 */
public class ClienteRepository {

    /**
     * Gerenciador de entidades para manipulação das operações JPA.
     */
    private final EntityManager gere;

    /**
     * DAO genérico para operações básicas de persistência com Cliente.
     */
    private final DAOGenerico<Cliente> daoGenerico;

    /**
     * Construtor que recebe o EntityManager e inicializa o DAO genérico.
     *
     * @param gere o EntityManager usado para comunicação com o banco
     */
    public ClienteRepository(EntityManager gere) {
        this.gere = gere;
        this.daoGenerico = new DAOGenerico<>(gere);
    }

    /**
     * Busca um cliente no banco pelo seu identificador único.
     *
     * @param id identificador do cliente
     * @return o cliente encontrado ou null se não existir
     */
    public Cliente buscaPorId(Integer id) {
        return daoGenerico.buscaPorId(Cliente.class, id);
    }

    /**
     * Salva ou atualiza os dados de um cliente no banco.
     *
     * @param cliente a entidade Cliente a ser salva ou atualizada
     * @return a entidade Cliente persistida
     */
    public Cliente salva(Cliente cliente) {
        return daoGenerico.salva(cliente);
    }
}
