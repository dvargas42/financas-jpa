package br.com.alura.financas.teste;

import javax.persistence.EntityManager;

import br.com.alura.financas.dao.MovimentacaoDao;
import br.com.alura.financas.modelo.Conta;
import br.com.alura.financas.util.JPAUtil;

public class TesteConsultaComDAO {
	public static void main(String[] args) {
		EntityManager manager = new JPAUtil().getEntityManager();
		Conta conta = new Conta();
		conta.setId(5);
		
		MovimentacaoDao dao = new MovimentacaoDao(manager);
		Double mediaDaConta = dao.mediaDaConta(conta);
		
		System.out.println("Media da Conta: " + mediaDaConta);
	}
}
