package org.locadora.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Representa a associação entre um {@link Jogo} e uma {@link Plataforma},
 * incluindo o preço de locação diária para essa combinação.
 */
@Entity
public class JogoPlataforma implements EntidadeBase {

    /**
     * Identificador único da entidade. Gerado automaticamente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Referência para o jogo relacionado.
     */
    @ManyToOne
    @JoinColumn(name = "jogo_id")
    private Jogo jogo;

    /**
     * Referência para a plataforma relacionada.
     * O {@code CascadeType.PERSIST} garante que a plataforma será salva junto,
     * caso ainda não exista no banco.
     */
    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "plataforma_id")
    private Plataforma plataforma;

    /**
     * Preço diário de locação do jogo nesta plataforma.
     */
    private BigDecimal precoDiario;

    /**
     * Construtor padrão (necessário para o JPA).
     */
    public JogoPlataforma() {}

    /**
     * Construtor com parâmetros.
     *
     * @param jogo o jogo associado
     * @param plataforma a plataforma associada
     * @param precoDiario o preço de locação por dia
     */
    public JogoPlataforma(Jogo jogo, Plataforma plataforma, BigDecimal precoDiario) {
        this.jogo = jogo;
        this.plataforma = plataforma;
        this.precoDiario = precoDiario;
    }

    /**
     * Retorna o ID da entidade.
     * @return o identificador único
     */
    public Integer getId() { return id; }

    /**
     * Retorna o jogo associado.
     * @return o jogo
     */
    public Jogo getJogo() { return jogo; }

    /**
     * Define o jogo associado.
     * @param jogo o jogo a ser atribuído
     */
    public void setJogo(Jogo jogo) { this.jogo = jogo; }

    /**
     * Retorna a plataforma associada.
     * @return a plataforma
     */
    public Plataforma getPlataforma() { return plataforma; }

    /**
     * Define a plataforma associada.
     * @param plataforma a plataforma a ser atribuída
     */
    public void setPlataforma(Plataforma plataforma) { this.plataforma = plataforma; }

    /**
     * Retorna o preço diário de locação.
     * @return o valor diário
     */
    public BigDecimal getPrecoDiario() { return precoDiario; }

    /**
     * Define o preço diário de locação.
     * @param precoDiario o valor a ser atribuído
     */
    public void setPrecoDiario(BigDecimal precoDiario) { this.precoDiario = precoDiario; }

    /**
     * Verifica se duas instâncias são iguais com base no ID.
     * @param o objeto a ser comparado
     * @return {@code true} se os IDs forem iguais
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        JogoPlataforma that = (JogoPlataforma) o;
        return Objects.equals(id, that.id);
    }

    /**
     * Gera o hashCode com base no ID.
     * @return o hash gerado
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
