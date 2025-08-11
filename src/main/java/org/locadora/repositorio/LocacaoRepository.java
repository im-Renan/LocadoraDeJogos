package org.locadora.repositorio;

import jakarta.persistence.EntityManager;
import org.locadora.modelo.Locacao;

/**
 * Repositório para operações de persistência da entidade {@link Locacao}.
 */
public class LocacaoRepository {

    /**
     * Gerenciador de entidades JPA para comunicação com o banco de dados.
     */
    private final EntityManager gere;

    /**
     * Construtor que recebe o EntityManager para manipulação das entidades.
     *
     * @param gere o EntityManager usado para operações de persistência
     */
    public LocacaoRepository(EntityManager gere) {
        this.gere = gere;
    }

    /**
     * Salva uma nova locação ou atualiza uma existente no banco de dados.
     *
     * @param locacao objeto {@link Locacao} a ser salvo ou atualizado
     * @return a locação persistida ou mesclada
     */
    public Locacao salvar(Locacao locacao) {
        if (locacao.getId() == null) {
            gere.persist(locacao);
            return locacao;
        } else {
            return gere.merge(locacao);
        }
    }
}
