package com.example.atividade1_ac1.repositories;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.atividade1_ac1.models.Aluno;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
public class AlunoRepository {
    @Autowired
    private EntityManager entityManager;

    //Seleciona todos os Alunos
    public List<Aluno> selecionarTodos() {
        return entityManager.createQuery(
                "FROM Aluno p", Aluno.class).getResultList();
    }
    //Seleciona Alunos por Id
    public Aluno selecionarPorId(Long id) {
        return entityManager.find(Aluno.class, id);
    }

    @Transactional //Exclui os alunos que são puxados com o métodos selecionarPorId
    public void excluir(Long id) {
         Aluno aluno = selecionarPorId(id);
        if (aluno != null) {
            entityManager.remove(aluno);
        }
    }

        @Transactional //Insere aluno e da UPDATE se ja existir
    public Aluno inserir(Aluno aluno) {
        return entityManager.merge(aluno);
    }

    @Transactional //Edita o Aluno
    public Aluno editar(Aluno aluno) {
        return entityManager.merge(aluno);
    }

}

