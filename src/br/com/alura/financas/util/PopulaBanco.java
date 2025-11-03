package br.com.alura.financas.util;

import javax.persistence.EntityManager;

import br.com.alura.financas.modelo.Conta;

public class PopulaBanco {

	public static void main(String[] args) {
		EntityManager em = new JPAUtil().getEntityManager();
		em.getTransaction().begin();

		String[] banco = { "001 - BANCO DO BRASIL", "237 - BANCO BRADESCO", "341 - BANCO ITAU UNIBANCO",
				"033 - BANCO SANTANDER", "104 - CAIXA ECONOMICA FEDERAL" };

		Conta[] contas = new Conta[5];
		
		for (int i = 0; i < contas.length ; i++) {
			Conta conta = new Conta();
			conta.setTitular("Usuario teste " + (i + 1));
			conta.setAgencia("00" + (i + 1));
			conta.setNumero("000" + (i + 1) * 10 + i);
			conta.setBanco(banco[i]);
			
			contas[i] = conta;
		}
		
		for (int i = 0; i < 5; i++) {
			em.persist(contas[i]);
		}
		
		em.getTransaction().commit();
		em.close();
	}
}
