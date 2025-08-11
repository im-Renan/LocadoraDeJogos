package org.locadora.modelo;

/**
 * Interface base para entidades do sistema.
 *
 * Garante que todas as entidades implementem o método {@code getId()},
 * que retorna o identificador único da entidade.
 */
public interface EntidadeBase {

    /**
     * Retorna o identificador único da entidade.
     *
     * @return o ID da entidade
     */
    Integer getId();
}
