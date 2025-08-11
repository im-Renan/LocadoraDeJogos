package org.locadora.service;

import jakarta.persistence.EntityManager;
import org.locadora.modelo.Jogo;
import org.locadora.modelo.JogoPlataforma;
import org.locadora.modelo.Plataforma;
import org.locadora.repositorio.JogoRepository;
import org.locadora.repositorio.PlataformaRepository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Serviço responsável pela lógica de negócio relacionada à entidade {@link Jogo}
 * e suas associações com plataformas.
 */
public class JogoService {

    /**
     * Gerenciador de entidades JPA para comunicação com o banco de dados.
     */
    private final EntityManager e1;

    /**
     * Repositório para operações de persistência com a entidade {@link Jogo}.
     */
    private final JogoRepository jogoRepo;

    /**
     * Repositório para operações de persistência com a entidade {@link Plataforma}.
     */
    private final PlataformaRepository plataformaRepo;

    /**
     * Construtor que recebe o EntityManager e inicializa os repositórios.
     *
     * @param e1 o EntityManager usado para operações de persistência
     */
    public JogoService(EntityManager e1) {
        this.e1 = e1;
        this.jogoRepo = new JogoRepository(e1);
        this.plataformaRepo = new PlataformaRepository(e1);
    }

    /**
     * Cria e salva um novo jogo com o título e uma lista de plataformas associadas.
     * Para cada nome de plataforma informado, busca a plataforma no banco; se não existir, cria uma nova.
     * Associa cada plataforma ao jogo com o preço diário informado.
     * A operação é realizada dentro de uma transação, com rollback em caso de falha.
     *
     * @param titulo          título do jogo a ser salvo
     * @param nomesPlataformas lista de nomes de plataformas associadas ao jogo
     * @param precoDiario     preço diário de aluguel do jogo para cada plataforma
     * @return o jogo recém-criado e persistido
     */
    public Jogo salvar(String titulo, List<String> nomesPlataformas, BigDecimal precoDiario) {
        e1.getTransaction().begin();

        try {
            Jogo novoJogo = new Jogo(titulo);

            for (String nomePlataforma : nomesPlataformas) {
                Plataforma plataforma = plataformaRepo.buscaPorNome(nomePlataforma);
                if (plataforma == null) {
                    plataforma = new Plataforma(nomePlataforma);
                }

                JogoPlataforma jogoPlataforma = new JogoPlataforma();
                jogoPlataforma.setPlataforma(plataforma);
                jogoPlataforma.setPrecoDiario(precoDiario);

                novoJogo.adicionarPlataforma(jogoPlataforma);
            }

            jogoRepo.salva(novoJogo);

            e1.getTransaction().commit();
            return novoJogo;

        } catch (Exception e) {
            if (e1.getTransaction().isActive()) {
                e1.getTransaction().rollback();
            }
            throw new RuntimeException("Falha ao salvar o jogo: " + e.getMessage(), e);
        }
    }
}
