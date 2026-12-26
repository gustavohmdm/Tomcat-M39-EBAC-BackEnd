package br.com.gustavohmdm.dao;

import java.util.List;

import javax.enterprise.context.ApplicationScoped;
import javax.persistence.EntityManager;

import br.com.gustavohmdm.domain.Carro;
import br.com.gustavohmdm.util.JPAUtil;

@ApplicationScoped
public class CarroDAO implements ICarroDAO {

    @Override
    public Carro cadastrar(Carro carro) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(carro);

            em.getTransaction().commit();

            return carro;

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    @Override
    public void excluir(Carro carro) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            Carro entidade = em.find(Carro.class, carro.getId());

            if (entidade != null) {
                em.remove(entidade);
            }

            em.getTransaction().commit();

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    @Override
    public Carro alterar(Carro carro) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            Carro entidade = em.merge(carro);

            em.getTransaction().commit();

            return entidade;

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    @Override
    public Carro consultar(Long id) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.find(Carro.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Carro> listarTodos() {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                "SELECT c FROM Carro c", Carro.class
            ).getResultList();

        } finally {
            em.close();
        }
    }
}