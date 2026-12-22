package br.com.gustavohmdm.service;

import java.util.List;

import br.com.gustavohmdm.domain.Carro;

public interface ICarroService {

	public Carro cadastrar(Carro produto);

	public void excluir(Carro produto);
	
	public Carro alterar(Carro produto);

	public Carro consultar(Long id);
	
	 public List<Carro> listarTodos();
}
