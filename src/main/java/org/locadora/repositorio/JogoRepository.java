package org.locadora.repositorio;

import jakarta.persistence.EntityManager;
import org.locadora.modelo.Jogo;

import java.util.List;

/**
 * Repositório para operações de persistência e consulta da entidade {@link Jogo}.
 */
public class JogoRepository {

    /**
     * Gerenciador de entidades JPA para comunicação com o banco de dados.
     */
    private final EntityManager gere;

    /**
     * Construtor que recebe o EntityManager para manipulação das entidades.
     *
     * @param gere o EntityManager usado para operações de persistência
     */
    public JogoRepository(EntityManager gere) {
        this.gere = gere;
    }

    /**
     * Salva um novo jogo ou atualiza um existente no banco de dados.
     *
     * @param jogo objeto {@link Jogo} a ser salvo ou atualizado
     * @return o jogo persistido ou mesclado
     */
    public Jogo salva(Jogo jogo) {
        if (jogo.getId() == null) {
            gere.persist(jogo);
            return jogo;
        } else {
            return gere.merge(jogo);
        }
    }

    /**
     * Busca uma lista de jogos cujo título contenha o texto informado, ignorando maiúsculas/minúsculas.
     *
     * @param titulo texto parcial do título a ser buscado
     * @return lista de jogos que correspondem ao filtro
     */
    public List<Jogo> buscaPorTitulo(String titulo) {
        return gere.createQuery("select j from Jogo j where upper(j.titulo) like :titulo", Jogo.class)
                .setParameter("titulo", "%" + titulo.toUpperCase() + "%")
                .getResultList();
    }
}
