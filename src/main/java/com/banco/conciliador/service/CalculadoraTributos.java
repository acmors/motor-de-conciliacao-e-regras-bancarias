package com.banco.conciliador.service;

/**
 * Calcula IOF regressivo, IR regressivo e Valor Líquido usando BigDecimal (nunca double).
 *
 * TODO (Etapa 3):
 * - LCI e LCA: isentos de IOF e IR.
 * - CDB e TESOURO:
 *     1) rendimento = valorBruto * 0.10 (10%)
 *     2) IOF sobre rendimento se diasAplicado < 30 (tabela regressiva oficial)
 *     3) IR regressivo sobre (rendimento - iof): <=180 (22.5%), <=360 (20%), <=720 (17.5%), >720 (15%)
 *     4) valorLiquido = valorBruto - iof - ir (arredondamento HALF_UP com 2 casas)
 */
public class CalculadoraTributos {

}
