package com.banco.conciliador.service;

/**
 * Núcleo de conciliação em tempo O(n) usando Set e Map.
 *
 * TODO (Etapa 4):
 * - Detectar duplicatas no interno e no externo usando Set<String>.
 * - Indexar as liquidações externas em Map<String, LiquidacaoExterna>.
 * - Cruzar interno vs externo detectando:
 *     * FALTANTE_EXTERNO
 *     * DIVERGENCIA_VALOR (use compareTo != 0 no BigDecimal!)
 *     * DIVERGENCIA_STATUS
 *     * ORFA_EXTERNO (existe no externo mas não no interno)
 * - Agrupar o total líquido das operações conciliadas por cliente_id usando Map<String, BigDecimal>.
 */
public class MotorConciliacao {

}
