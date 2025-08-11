package org.locadora.repositorio;

import jakarta.persistence.EntityManager;
import org.locadora.modelo.JogoPlataforma;

/**
 * Repositório para operações de persistência da entidade {@link JogoPlataforma}.
 */
public class JogoPlataformaRepository {

    /**
     * DAO genérico para operações básicas de persistência com JogoPlataforma.
     */
    private final DAOGenerico<JogoPlataforma> dao;

    /**
     * Gerenciador de entidades JPA para comunicação com o banco de dados.
     */
    private final EntityManager e1;

    /**
     * Construtor que recebe o EntityManager e inicializa o DAO genérico.
     *
     * @param e1 o EntityManager usado para manipulação das entidades
     */
    public JogoPlataformaRepository(EntityManager e1) {
        this.e1 = e1;
        this.dao = new DAOGenerico<>(e1);
    }

    /**
     * Busca um JogoPlataforma pelo seu identificador único.
     *
     * @param id identificador do JogoPlataforma
     * @return o objeto JogoPlataforma encontrado ou null se não existir
     */
    public JogoPlataforma buscaPorId(Integer id) {
        return dao.buscaPorId(JogoPlataforma.class, id);
    }
}
