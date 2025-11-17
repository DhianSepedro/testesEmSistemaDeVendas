package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Carrinho {
    private final Map<Produto, Integer> itens = new HashMap<>();

    public void adicionar(Produto produto, int quantidade) throws QuantidadeInvalidaException {
        if (produto == null) {
            throw new IllegalArgumentException("Produto não pode ser nulo");
        }
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade a ser adicionada ao carrinho deve ser maior que zero");
        }
        itens.put(produto, itens.getOrDefault(produto, 0) + quantidade);
    }

    public BigDecimal getSubtotal() {
        BigDecimal subtotal = BigDecimal.ZERO;

        for (Map.Entry<Produto, Integer> entry : itens.entrySet()) {
            Produto produto = entry.getKey();
            int quantidade = entry.getValue();

            BigDecimal totalItem = produto.getPrecoUnitario()
                                        .multiply(new BigDecimal(quantidade));
            
            subtotal = subtotal.add(totalItem);
        }
        

        return UtilDinheiro.arredondar2(subtotal);
    }

    public BigDecimal getTotalCom(PoliticaDesconto politica) {
        if (politica == null) {
            throw new IllegalArgumentException("Política de desconto não pode ser nula");
        }
        BigDecimal subtotal = this.getSubtotal();
        BigDecimal totalComDesconto = politica.aplicar(subtotal);
        

        if (totalComDesconto.compareTo(BigDecimal.ZERO) < 0) {
            return UtilDinheiro.arredondar2(BigDecimal.ZERO);
        }
        
        return UtilDinheiro.arredondar2(totalComDesconto);
    }

    public int getTotalItens() {
        int total = 0;
        for (int qtde : itens.values()) {
            total += qtde;
        }
        return total;
    }
}