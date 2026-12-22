package br.com.gustavohmdm.controller;

import java.io.Serializable;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.com.gustavohmdm.domain.Carro;
import br.com.gustavohmdm.service.ICarroService;

@Named
@ViewScoped
public class CarroController implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Carro carro;
	
	private List<Carro> carros;
	
	@Inject
	private ICarroService carroService;
	
	private Boolean isUpdate;
	
	@PostConstruct
    public void init() {
		try {
			this.setIsUpdate(false);
			this.carro = new Carro();
			this.carros = carroService.listarTodos();
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage("growl", new FacesMessage("Erro ao tentar listar os carros"));
		}
	}
	
	public void cancel() {
		try {
			this.setIsUpdate(false);
			this.carro = new Carro();
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage("growl", new FacesMessage("Erro ao tentar cancelar ação"));
		}
		
    } 
	
	public void edit(Carro carro) {
		try {
			this.setIsUpdate(true);
			this.carro = carro;
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage("growl", new FacesMessage("Erro ao tentar excluir o carro"));
		}
    } 
	
	public void delete(Carro carro) {
		try {
			carroService.excluir(carro);
			this.carros = carroService.listarTodos();
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage("growl", new FacesMessage("Erro ao tentar excluir o carro"));
		}
    } 
	
	public void add() {
		try {
			carroService.cadastrar(carro);
			this.carros = carroService.listarTodos();
			this.carro = new Carro();
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage("growl", new FacesMessage("Erro ao tentar criar o carro"));
		}
    }

    public void update() {
    	try {
			carroService.alterar(this.carro);
			this.carros = carroService.listarTodos();
			cancel();
			FacesContext.getCurrentInstance().addMessage("growl", new FacesMessage("carro Atualiado com sucesso"));
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage("growl", new FacesMessage("Erro ao tentar atualizar o carro"));
		}
    }

	public Carro getCarro() {
		return carro;
	}

	public void setCarro(Carro carro) {
		this.carro = carro;
	}

	public Boolean getIsUpdate() {
		return isUpdate;
	}

	public void setIsUpdate(Boolean isUpdate) {
		this.isUpdate = isUpdate;
	}
	
	public List<Carro> getCarros() {
	    return carros;
	}
}
