package org.locadora.repositorio;

import jakarta.persistence.EntityManager;
import org.locadora.modelo.EntidadeBase;

import java.util.Objects;

/**
 * Classe genérica para operações básicas de persistência (CRUD) em entidades que implementam {@link EntidadeBase}.
 *
 * @param <Entidade> tipo da entidade que estende {@link EntidadeBase}
 */
class DAOGenerico<Entidade extends EntidadeBase> {

    /**
     * Gerenciador de entidades para manipulação das operações JPA.
     */
    private final EntityManager manager;

    /**
     * Construtor que recebe o {@link EntityManager} para interação com o banco de dados.
     *
     * @param manager gerenciador de entidades JPA
     */
    DAOGenerico(EntityManager manager) {
        this.manager = manager;
    }

    /**
     * Busca uma entidade pelo seu ID.
     *
     * @param clazz classe da entidade
     * @param id    identificador da entidade
     * @return a entidade encontrada ou null se não existir
     */
    Entidade buscaPorId(Class<Entidade> clazz, Integer id) {
        return manager.find(clazz, id);
    }

    /**
     * Salva ou atualiza a entidade no banco de dados.
     * Se o ID for nulo, persiste uma nova entidade.
     * Caso contrário, faz o merge para atualizar a existente.
     *
     * @param objt entidade a ser salva ou atualizada
     * @return a entidade persistida ou mesclada
     */
    Entidade salva(Entidade objt) {
        // Se o ID do objeto é nulo, significa que ele é novo e deve ser inserido.
        if(Objects.isNull(objt.getId())) {
            this.manager.persist(objt);
        } else {
            // Caso contrário, ele já existe e deve ser atualizado, uma implementação que pode ser necessária no futuro
            objt = this.manager.merge(objt);
        }
        return objt;
    }
}
