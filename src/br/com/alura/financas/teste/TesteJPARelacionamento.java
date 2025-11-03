package br.com.alura.financas.teste;

import java.math.BigDecimal;
import java.util.Calendar;

import javax.persistence.EntityManager;

import br.com.alura.financas.modelo.Conta;
import br.com.alura.financas.modelo.Movimentacao;
import br.com.alura.financas.modelo.TipoMovimentacao;
import br.com.alura.financas.util.JPAUtil;

public class TesteJPARelacionamento {
	public static void main(String[] args) {
		EntityManager manager = new JPAUtil().getEntityManager();
		criarMovimentacao(manager);

	}
	
	private static void criarMovimentacao(EntityManager manager) {
		Conta conta = new Conta();
		conta.setTitular("Deoclides Ribeiro");
		conta.setBanco("Itau");
		conta.setNumero("123456");
		conta.setAgencia("321");
		
		Movimentacao movimentacao = new Movimentacao();
		movimentacao.setData(Calendar.getInstance());
		movimentacao.setDescricao("Conta de luz");
		movimentacao.setTipoMovimentacao(TipoMovimentacao.SAIDA);
		movimentacao.setValor(new BigDecimal("123.9"));
		movimentacao.setConta(conta);
		
		manager.getTransaction().begin();
		
		manager.persist(conta);
		manager.persist(movimentacao);
		
		manager.getTransaction().commit();
		manager.close();
	}
}
