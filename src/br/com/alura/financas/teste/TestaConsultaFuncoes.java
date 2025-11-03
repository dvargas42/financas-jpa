package br.com.alura.financas.teste;

import java.math.BigDecimal;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import br.com.alura.financas.dao.MovimentacaoDao;
import br.com.alura.financas.modelo.Conta;
import br.com.alura.financas.modelo.TipoMovimentacao;
import br.com.alura.financas.util.JPAUtil;

public class TestaConsultaFuncoes {

	public static void main(String[] args) {
		EntityManager manager = new JPAUtil().getEntityManager();
//		imprimirSomaDosValores(manager);
//		imprimirMediaDosValores(manager);
		Conta conta = new Conta();
		conta.setId(3);
		
		TypedQuery<Double> query = manager.createNamedQuery("mediaDaContaPeloTipoMovimentacao", Double.class);
		
		query.setParameter("pConta", conta);
		query.setParameter("pTipo", TipoMovimentacao.SAIDA);
		
		Double media = query.getSingleResult();
		System.out.println("Media: " + media);
	}
	
	
	private static void imprimirMediaDosValores(EntityManager manager) {
		Conta conta = new Conta();
		conta.setId(3);
		
		MovimentacaoDao dao = new MovimentacaoDao(manager);
		Double media = dao.mediaDaContaPeloTipo(TipoMovimentacao.SAIDA, conta);
		
		System.out.println("Media: " + media);
	}


	public static void imprimirSomaDosValores(EntityManager manager) {
		Conta conta = new Conta();
		conta.setId(3);
		
		TypedQuery<BigDecimal> query = manager.createQuery("select sum(m.valor) from Movimentacao m where m.conta = :pConta "
				+ "and m.tipoMovimentacao = :pTipo", BigDecimal.class);
		
		query.setParameter("pConta", conta);
		query.setParameter("pTipo", TipoMovimentacao.ENTRADA);
		
		BigDecimal soma = query.getSingleResult();
		System.out.println("Soma: " + soma);
	}
}
