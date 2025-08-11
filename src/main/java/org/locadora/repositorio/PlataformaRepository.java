package org.locadora.repositorio;

import jakarta.persistence.*;
import org.locadora.modelo.*;

/**
 * Repositório para operações de persistência e consulta da entidade {@link Plataforma}.
 */
public class PlataformaRepository {

    /**
     * Gerenciador de entidades JPA para comunicação com o banco de dados.
     */
    private final EntityManager gere;

    /**
     * Construtor que recebe o EntityManager para manipulação das entidades.
     *
     * @param gere o EntityManager usado para operações de persistência
     */
    public PlataformaRepository(EntityManager gere) {
        this.gere = gere;
    }

    /**
     * Busca uma plataforma pelo seu nome.
     *
     * @param nome nome da plataforma a ser buscada
     * @return a plataforma encontrada ou null se nenhuma plataforma com o nome existir
     */
    public Plataforma buscaPorNome(String nome) {
        try {
            return gere.createQuery("select p from Plataforma p where p.nome = :nome", Plataforma.class)
                    .setParameter("nome", nome)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
