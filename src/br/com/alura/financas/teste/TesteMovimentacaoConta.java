package br.com.alura.financas.teste;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import br.com.alura.financas.modelo.Conta;
import br.com.alura.financas.modelo.Movimentacao;
import br.com.alura.financas.util.JPAUtil;

public class TesteMovimentacaoConta {

	public static void main(String[] args) {
		EntityManager manager = new JPAUtil().getEntityManager();
//		imprimirTitularAtravesDeMovimentacao(manager);
//		imprimirTotalDeMovimentacoesDeUmaConta(manager);
//		imprimirDetalhesDeMovimentacoesDeUmaContaLazy(manager);
//		imprimirTotalDeMovimentacoesDeUmaContaEager(manager);
//		lazyFetchComErroAoFecharOManager(manager);
		lazyFetchSemErroAoFecharOManager(manager);
	}

	private static void lazyFetchSemErroAoFecharOManager(EntityManager manager) {
		Query query = manager.createQuery("select c from Conta c join fetch c.movimentacoes where c.id = :pId");
		query.setParameter("pId", 2);
		Conta conta = (Conta) query.getSingleResult();
		manager.close();
		
		System.out.println(conta.getMovimentacoes().size());
	}

	private static void lazyFetchComErroAoFecharOManager(EntityManager manager) {
		Conta conta = manager.find(Conta.class, 2);
		manager.close();
		System.out.println(conta.getMovimentacoes().size());
		
	}

	private static void imprimirTotalDeMovimentacoesDeUmaContaEager(EntityManager manager) {
		Query query = manager.createQuery("select c from Conta c join fetch c.movimentacoes");
		List<Conta> contas = query.getResultList();
		
		for (Conta conta: contas) {
			System.out.println("Numero de movimentacoes: " + conta.getMovimentacoes().size());
		}
	}

	private static void imprimirDetalhesDeMovimentacoesDeUmaContaLazy(EntityManager manager) {
		Query query = manager.createQuery("select c from Conta c");
		List<Conta> contas = query.getResultList();
		
		for (Conta conta: contas) {
			System.out.println("Numero de movimentacoes: " + conta.getMovimentacoes().size());
		}
	}

	private static void imprimirTotalDeMovimentacoesDeUmaConta(EntityManager manager) {
		Conta conta = manager.find(Conta.class, 1);
		System.out.println(conta.getMovimentacoes().size());
		
	}

	public static void imprimirTitularAtravesDeMovimentacao(EntityManager manager) {
		Movimentacao movimentacao = manager.find(Movimentacao.class, 2);

		System.out.println("Titular da conta: " + movimentacao.getConta().getTitular());
	}
}
