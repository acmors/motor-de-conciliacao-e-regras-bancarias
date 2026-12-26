package com.banco.conciliador.model;

import java.math.BigDecimal;
import java.util.Objects;


public class TransacaoInterna {
	private final String idOperacao;
	private final String clienteId;
	private final TipoAtivo ativo;
	private final BigDecimal valorBruto;
	private final int diasAplicado;
	private final StatusOperacao status;
	
    public TransacaoInterna(String idOperacao, String clienteId, TipoAtivo ativo, BigDecimal valorBruto, int diasAplicado, StatusOperacao status) {
        this.idOperacao = idOperacao;
        this.clienteId = clienteId;
        this.ativo = ativo;
        this.valorBruto = valorBruto;
        this.diasAplicado = diasAplicado;
        this.status = status;
    }

	public String getIdOperacao() {
		return idOperacao;
	}

	public String getClienteId() {
		return clienteId;
	}

	public TipoAtivo getAtivo() {
		return ativo;
	}

	public BigDecimal getValorBruto() {
		return valorBruto;
	}

	public int getDiasAplicado() {
		return diasAplicado;
	}

	public StatusOperacao getStatus() {
		return status;
	}
}
