package br.com.gustavohmdm.dao;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import br.com.gustavohmdm.domain.Carro;

@Stateless
public class CarroDAO implements ICarroDAO {
	
	@PersistenceContext
	private EntityManager entityManager;
		
	@Override
	public Carro cadastrar(Carro carro) {
		entityManager.persist(carro);
		return carro;
	}

	@Override
	public void excluir(Carro carro) {
		if (entityManager.contains(carro)) {
	           entityManager.remove(carro);
	           } else {
	            Carro managedCustomer = entityManager.find(Carro.class, carro.getId());
	            if (managedCustomer != null) {
	            	entityManager.remove(managedCustomer);
	            }
	        }
		}

	@Override
	public Carro alterar(Carro carro)  {
		Carro entity = entityManager.merge(carro);
		return entity;
	}

	@Override
	public Carro consultar(Long id) {
		Carro entity = entityManager.find(Carro.class, id);
		return entity;
	}
	
	@Override
	public List<Carro> listarTodos() {
	    return entityManager
	        .createQuery("SELECT c FROM Carro c", Carro.class)
	        .getResultList();
	}
}
