package br.icev.vendas;

import java.math.BigDecimal;
import java.util.Map;

public class Pedido {
    public enum Status { PAGO }

    private final Map<String, Integer> itensPorCodigo;
    private final BigDecimal totalPago;
    private final String codigoAutorizacao;
    private final Status status;

    public Pedido(Map<String, Integer> itensPorCodigo, BigDecimal totalPago,
                  String codigoAutorizacao, Status status) {
        if (itensPorCodigo == null) {
            throw new IllegalArgumentException("Mapa de itens não pode ser nulo");
        }
        if (totalPago == null) {
            throw new IllegalArgumentException("Total pago não pode ser nulo");
        }
        if (codigoAutorizacao == null) {
            throw new IllegalArgumentException("Código de autorização não pode ser nulo");
        }
        if (status == null) {
            throw new IllegalArgumentException("Status não pode ser nulo");
        }
        this.itensPorCodigo = itensPorCodigo;
        this.totalPago = totalPago;
        this.codigoAutorizacao = codigoAutorizacao;
        this.status = status;
    }

    public BigDecimal getTotalPago() { return this.totalPago; }
    public String getCodigoAutorizacao() { return this.codigoAutorizacao; }
    public Status getStatus() { return this.status; }
    
    public int getQuantidadeItem(String codigo) {
        return this.itensPorCodigo.getOrDefault(codigo, 0);
    }
}