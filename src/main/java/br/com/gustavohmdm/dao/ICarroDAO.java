package br.com.gustavohmdm.dao;

import java.util.List;

import br.com.gustavohmdm.domain.Carro;

public interface ICarroDAO {

    public Carro cadastrar(Carro produto);

    public void excluir(Carro produto);

    public Carro alterar(Carro produto);

    public Carro consultar(Long id);
    
    public List<Carro> listarTodos();
}