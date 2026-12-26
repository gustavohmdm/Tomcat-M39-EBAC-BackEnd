package br.com.gustavohmdm.service;

import java.util.List;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import br.com.gustavohmdm.dao.ICarroDAO;
import br.com.gustavohmdm.domain.Carro;

@ApplicationScoped
public class CarroService implements ICarroService {
	
	@Inject
	private ICarroDAO dao;
	
	@Override
	public Carro cadastrar(Carro carro) {
		return this.dao.cadastrar(carro);
	}

	@Override
	public void excluir(Carro carro) {
		this.dao.excluir(carro);
	}

	@Override
	public Carro alterar(Carro carro)  {
		return this.dao.alterar(carro);
	}

	@Override
	public Carro consultar(Long id) {
		return this.dao.consultar(id);
	}
	
	@Override
	public List<Carro> listarTodos() {
	    return dao.listarTodos();
	}
}
