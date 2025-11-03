package br.com.alura.financas.util;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Random;

import javax.persistence.EntityManager;

import br.com.alura.financas.modelo.Conta;
import br.com.alura.financas.modelo.Movimentacao;
import br.com.alura.financas.modelo.TipoMovimentacao;

public class PopulaMovimentacao {

	public static void main(String[] args) {
		EntityManager em = new JPAUtil().getEntityManager();
		em.getTransaction().begin();

		String[] descricoes = { "Conta de luz - ABRIL/2012", "Salario - MAIO/2012",
				"Almoco no Restaurante - AGOSTO/2012", "Aluguel - MAIO/2012", "Salario - FEVEREIRO/2012",
				"Conta de telefone - SETEMBRO/2011", "Salario - MAIO/2012", "Conta de telefone - SETEMBRO/2011",
				"Aniversario - MAIO/2011", "Lanche - JULHO/2011", "Presente - DEZEMBRO/2011", "Bonus - JANEIRO/2012",
				"Carnaval - MARCO/2012", "Salario - ABRIL/2012", "Bonus - JANEIRO/2012" };
		int contador = 0;
		Movimentacao[] movimentacoes = new Movimentacao[15];

		for (int i = 1; i <= 5; i++) {
			Conta conta = em.find(Conta.class, i);

			for (int j = 0; j < 3; j++) {
				Movimentacao movimentacao = new Movimentacao();
				movimentacao.setConta(conta);
				movimentacao.setData(Calendar.getInstance());
				movimentacao.setDescricao(descricoes[j + contador]);
				Float valor = new Random().nextFloat();
				movimentacao.setValor(new BigDecimal(valor * 2000));
				
				movimentacao.setTipoMovimentacao(
						descricoes[j + contador].contains("Bonus") || descricoes[j + contador].contains("Salario")
								? TipoMovimentacao.ENTRADA
								: TipoMovimentacao.SAIDA);
				movimentacoes[j + contador] = movimentacao;
				if (j == 2) {
					contador += 3;
				}
			}
		}

		for (int i = 0; i < movimentacoes.length; i++) {
			em.persist(movimentacoes[i]);
//			System.out.println("  xxx  ");
//			System.out.println(movimentacoes[i].getDescricao());
//			System.out.println(movimentacoes[i].getConta());
//			System.out.println(movimentacoes[i].getData());
//			System.out.println(movimentacoes[i].getTipoMovimentacao());
//			System.out.println(movimentacoes[i].getValor());
		}
		em.getTransaction().commit();
		em.close();
	}
}
