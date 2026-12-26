package com.banco.conciliador.model;

import java.math.BigDecimal;

public class LiquidacaoExterna {
	private final String idOperacao;
	private final  BigDecimal valorLiquidado;
	private final StatusOperacao status;

	public LiquidacaoExterna(String idOperacao, BigDecimal valorLiquidado, StatusOperacao status) {
        this.idOperacao = idOperacao;
        this.valorLiquidado = valorLiquidado;
        this.status = status;
    }

	public String getIdOperacao() {
		return idOperacao;
	}

	public BigDecimal getValorLiquidado() {
		return valorLiquidado;
	}

	public StatusOperacao getStatus() {
		return status;
	}
}
