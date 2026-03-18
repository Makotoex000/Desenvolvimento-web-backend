package com.example.exemplojpa.repositories;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.exemplojpa.models.Titulacao;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
public class TitulacaoRepository {
    @Autowired
    private EntityManager entityManager;

    @Transactional
    public Titulacao salvar(Titulacao titulacao) {
        return entityManager.merge(titulacao);
    }

    public List<Titulacao> listar() {
        return entityManager.createQuery(
                "FROM Titulacao t", Titulacao.class).getResultList();
    }

    public Titulacao buscarPorId(Long id) {
        return entityManager.find(Titulacao.class, id);
    }

    @Transactional
    public void excluir(Long id) {
        Titulacao titulacao = buscarPorId(id);
        if (titulacao != null) {
            entityManager.remove(titulacao);
        }
    }
}
