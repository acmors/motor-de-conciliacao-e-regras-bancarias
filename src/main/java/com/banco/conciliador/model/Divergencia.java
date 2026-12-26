package com.banco.conciliador.model;

import java.math.BigDecimal;
import java.util.Objects;
public class Divergencia {

    private final String idOperacao;
    private final TipoDivergencia tipoDivergencia;
    private final BigDecimal valorInterno;
    private final BigDecimal valorExterno;
    private final String details;

    public Divergencia(String idOperacao, TipoDivergencia tipoDivergencia, BigDecimal valorInterno, BigDecimal valorExterno, String details){

        this.idOperacao = idOperacao;
        this.tipoDivergencia = tipoDivergencia;
        this.valorInterno = valorInterno;
        this.valorExterno = valorExterno;
        this.details = details;
    }

    public String getIdOperacao() {
        return idOperacao;
    }

    public TipoDivergencia getTipoDivergencia() {
        return tipoDivergencia;
    }

    public BigDecimal getValorInterno() {
        return valorInterno;
    }

    public BigDecimal getValorExterno() {
        return valorExterno;
    }

    public String getDetails() {
        return details;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Divergencia that = (Divergencia) o;
        return Objects.equals(idOperacao, that.idOperacao) && tipoDivergencia == that.tipoDivergencia && Objects.equals(valorInterno, that.valorInterno) && Objects.equals(valorExterno, that.valorExterno) && Objects.equals(details, that.details);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idOperacao, tipoDivergencia, valorInterno, valorExterno, details);
    }

    public String formatToCSVLine(){

        return String.join(",",
                idOperacao != null ? idOperacao : "",
                tipoDivergencia != null ? tipoDivergencia.name() : "",
                valorInterno != null ? valorInterno.toString() : "",
                valorExterno != null ? valorExterno.toString() : "",
                details != null ? details : ""
        );
    }
}
