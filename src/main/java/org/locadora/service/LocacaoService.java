package org.locadora.service;

import jakarta.persistence.EntityManager;
import org.locadora.modelo.*;
import org.locadora.repositorio.*;

import java.time.LocalDate;
import java.util.*;

/**
 * Serviço responsável pela lógica de negócio relacionada à entidade {@link Locacao}
 * e operações de aluguel de jogos.
 */
public class LocacaoService {

    /**
     * Gerenciador de entidades JPA para comunicação com o banco de dados.
     */
    private final EntityManager e1;

    /**
     * Repositório para operações de persistência com a entidade {@link Locacao}.
     */
    private final LocacaoRepository locacaoRepo;

    /**
     * Repositório para operações de persistência com a entidade {@link Cliente}.
     */
    private final ClienteRepository clienteRepo;

    /**
     * Repositório para operações de persistência com a entidade {@link JogoPlataforma}.
     */
    private final JogoPlataformaRepository jogoPlataformaRepo;

    /**
     * Construtor que recebe o EntityManager e inicializa os repositórios.
     *
     * @param e1 o EntityManager usado para operações de persistência
     */
    public LocacaoService(EntityManager e1) {
        this.e1 = e1;
        this.locacaoRepo = new LocacaoRepository(e1);
        this.clienteRepo = new ClienteRepository(e1);
        this.jogoPlataformaRepo = new JogoPlataformaRepository(e1);
    }

    /**
     * Realiza o processo de aluguel de jogos para um cliente específico.
     * Para cada item informado, cria-se um {@link ItemLocacao} com dias e quantidade.
     * A operação é feita dentro de uma transação, com rollback em caso de falha.
     *
     * @param clienteId       identificador do cliente que fará a locação
     * @param itensParaLocar  mapa onde a chave é o ID do {@link JogoPlataforma} e o valor é um array
     *                        contendo número de dias e quantidade a alugar
     * @return a {@link Locacao} criada e persistida no banco
     * @throws RuntimeException se cliente ou jogo/plataforma não forem encontrados, ou se ocorrer outro erro
     */
    public Locacao alugar(int clienteId, Map<Integer, int[]> itensParaLocar) {
        e1.getTransaction().begin();

        try {
            Cliente cliente = clienteRepo.buscaPorId(clienteId);
            if (cliente == null) {
                throw new RuntimeException("Cliente com ID " + clienteId + " não foi encontrado!");
            }

            Locacao novaLocacao = new Locacao(LocalDate.now(), cliente);

            for (Map.Entry<Integer, int[]> item : itensParaLocar.entrySet()) {
                Integer idDeJogoPlataforma = item.getKey();
                int[] valores = item.getValue();
                int dias = valores[0];
                int quantidade = valores[1];

                JogoPlataforma jogoPlataforma = jogoPlataformaRepo.buscaPorId(idDeJogoPlataforma);
                if (jogoPlataforma == null) {
                    throw new RuntimeException("Jogo/Plataforma com ID " + idDeJogoPlataforma + " não encontrado!");
                }

                ItemLocacao novo = new ItemLocacao();
                novo.setJogoPlataforma(jogoPlataforma);
                novo.setDias(dias);
                novo.setQuantidade(quantidade);

                novaLocacao.adicionarItem(novo);
            }

            locacaoRepo.salvar(novaLocacao);

            e1.getTransaction().commit();
            return novaLocacao;

        } catch (Exception e) {
            if (e1.getTransaction().isActive()) {
                e1.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao processar a locação: " + e.getMessage(), e);
        }
    }
}
