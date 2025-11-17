package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import br.icev.vendas.excecoes.SemEstoqueException;

import java.util.HashMap;
import java.util.Map;

public class Estoque {
    private final Map<String, Integer> estoque = new HashMap<>();

    public synchronized void adicionarEstoque(String codigo, int quantidade) throws QuantidadeInvalidaException {
        if (codigo == null) {
            throw new IllegalArgumentException("Código do produto não pode ser nulo");
        }
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade a ser adicionada deve ser maior que zero");
        }
        int quantidadeAtual = this.getDisponivel(codigo);
        estoque.put(codigo, quantidadeAtual + quantidade);
    }

    public synchronized int getDisponivel(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("Código do produto não pode ser nulo");
        }
        return estoque.getOrDefault(codigo, 0);//volta 0 se nao tiver estoque
    }

    public synchronized void reservar(String codigo, int quantidade)
            throws SemEstoqueException, QuantidadeInvalidaException {
        if (codigo == null) {
            throw new IllegalArgumentException("Código do produto não pode ser nulo");
        }
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade a ser reservada deve ser maior que zero");
        }

        int quantidadeDisponivel = this.getDisponivel(codigo);

        if (quantidadeDisponivel < quantidade) {
            throw new SemEstoqueException("Estoque insuficiente para o produto: " + codigo);
        }

        estoque.put(codigo, quantidadeDisponivel - quantidade);
    }
}