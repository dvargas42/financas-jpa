package br.com.alura.financas.dao;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import br.com.alura.financas.modelo.Conta;
import br.com.alura.financas.modelo.TipoMovimentacao;

public class MovimentacaoDao {

	private EntityManager manager;

	public MovimentacaoDao(EntityManager manager) {
		this.manager = manager;
	}

	public Double mediaDaContaPeloTipo(TipoMovimentacao tipo, Conta conta) {
		TypedQuery<Double> query = manager.createQuery(
				"select avg(m.valor) from Movimentacao m where m.conta = :pConta" + " and m.tipoMovimentacao = :pTipo",
				Double.class);

		query.setParameter("pConta", conta);
		query.setParameter("pTipo", tipo);

		Double media = query.getSingleResult();

		return media;
	}
	
	public Double mediaDaConta(Conta conta) {
		TypedQuery<Double> query = manager.createQuery(
				"select avg(m.valor) from Movimentacao m where m.conta = :pConta" + " and m.tipoMovimentacao = 'SAIDA'",
				Double.class);

		query.setParameter("pConta", conta);

		Double media = query.getSingleResult();

		return media;
	}
	
	public Long totalDeMovimentacoes(Conta conta) {
		Query query = manager.createNamedQuery("totalDeMovimentacoes");
		query.setParameter("pConta", conta);
		return (Long) query.getSingleResult();
	}
}
