package br.com.alura.financas.teste;

import javax.persistence.EntityManager;

import br.com.alura.financas.modelo.Conta;
import br.com.alura.financas.util.JPAUtil;

public class TesteJPA {
	public static void main(String[] args) {
		EntityManager manager = new JPAUtil().getEntityManager();
//		criarConta(manager);
//		AlterarConta(manager);
//		AlterarContaDeatached(manager);
		RemoverContaDeatached(manager);
	}
	
	private static void criarConta(EntityManager manager) {
		Conta conta = new Conta();
		conta.setTitular("Deoclides Ribeiro");
		conta.setBanco("Itau");
		conta.setNumero("123456");
		conta.setAgencia("321");
		
		manager.getTransaction().begin();
		manager.persist(conta);
		System.out.println(conta.getId());
//		conta.setTitular("Madalena Vargas");
		manager.getTransaction().commit();
		
		manager.close();
	}
	
	private static void AlterarConta(EntityManager manager) {
		manager.getTransaction().begin();
		Conta conta = manager.find(Conta.class, 2);
		
		conta.setTitular("Lilian Oliveira");
		
		System.out.println(conta.getTitular());
		
		manager.getTransaction().commit();
		manager.close();
	}
	
	private static void AlterarContaDeatached(EntityManager manager) {
		Conta conta = new Conta();
		conta.setId(3);
		conta.setTitular("Cesar Vargas");
		conta.setBanco("Bradesco");
		conta.setNumero("123456");
		conta.setAgencia("321");
		
		manager.getTransaction().begin();
		
		manager.merge(conta);
		
		System.out.println(conta.getId());
//		conta.setTitular("Madalena Vargas");
		manager.getTransaction().commit();
		
		manager.close();
	}
	
	private static void RemoverContaDeatached(EntityManager manager) {
		Conta conta = new Conta();
		conta.setId(3);
		conta.setTitular("Cesar Vargas");
		conta.setBanco("Bradesco");
		conta.setNumero("123456");
		conta.setAgencia("321");
		
		manager.getTransaction().begin();
		
		Conta contaARemover= manager.find(Conta.class, conta.getId());
		
		manager.remove(contaARemover);
		
		manager.getTransaction().commit();
		
		manager.close();
	}
}
