package org.locadora.modelo;

import jakarta.persistence.*;
import java.util.Objects;

/**
 * Representa um item de uma locação na locadora.
 *
 * Cada item está associado a um jogo/plataforma específico e contém
 * informações sobre a quantidade alugada e o número de dias.
 */
@Entity
public class ItemLocacao implements EntidadeBase {

    /**
     * Identificador único do item de locação.
     * Gerado automaticamente pelo banco de dados.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Número de dias pelos quais o item foi alugado.
     */
    private Integer dias;

    /**
     * Quantidade de unidades alugadas do item.
     */
    private Integer quantidade;

    /**
     * Referência à locação à qual este item pertence.
     * Relacionamento muitos-para-um com a entidade Locacao.
     */
    @ManyToOne
    @JoinColumn(name = "locacao_id")
    private Locacao locacao;

    /**
     * Jogo e plataforma associados a este item da locação.
     * Relacionamento muitos-para-um com a entidade JogoPlataforma.
     */
    @ManyToOne
    @JoinColumn(name = "jogoplataforma_id")
    private JogoPlataforma jogoPlataforma;

    // --- Getters e Setters ---

    /**
     * Retorna o ID do item de locação.
     *
     * @return o identificador do item
     */
    public Integer getId() { return id; }

    /**
     * Retorna o número de dias da locação.
     *
     * @return quantidade de dias
     */
    public Integer getDias() { return dias; }

    /**
     * Define o número de dias da locação.
     *
     * @param dias nova quantidade de dias
     */
    public void setDias(Integer dias) { this.dias = dias; }

    /**
     * Retorna a locação associada a este item.
     *
     * @return a locação
     */
    public Locacao getLocacao() { return locacao; }

    /**
     * Define a locação associada a este item.
     *
     * @param locacao a nova locação
     */
    public void setLocacao(Locacao locacao) { this.locacao = locacao; }

    /**
     * Retorna o jogo/plataforma associado ao item.
     *
     * @return o jogo com a plataforma
     */
    public JogoPlataforma getJogoPlataforma() { return jogoPlataforma; }

    /**
     * Define o jogo/plataforma associado ao item.
     *
     * @param jogoPlataforma novo jogo com plataforma
     */
    public void setJogoPlataforma(JogoPlataforma jogoPlataforma) { this.jogoPlataforma = jogoPlataforma; }

    /**
     * Retorna a quantidade de unidades alugadas.
     *
     * @return a quantidade
     */
    public Integer getQuantidade() { return quantidade; }

    /**
     * Define a quantidade de unidades alugadas.
     *
     * @param quantidade a nova quantidade
     */
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    // --- equals() e hashCode() ---

    /**
     * Compara este item de locação com outro objeto.
     * Dois itens são iguais se tiverem o mesmo ID.
     *
     * @param o o objeto a ser comparado
     * @return true se forem iguais, false caso contrário
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemLocacao that = (ItemLocacao) o;
        return Objects.equals(id, that.id);
    }

    /**
     * Retorna o hash code baseado no ID do item de locação.
     *
     * @return valor do hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
