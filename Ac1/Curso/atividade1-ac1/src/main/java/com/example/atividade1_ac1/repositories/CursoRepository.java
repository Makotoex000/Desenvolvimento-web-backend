package com.example.atividade1_ac1.repositories;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.atividade1_ac1.models.Curso;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;


@Repository
public class CursoRepository {
    @Autowired
    private EntityManager entityManager;

    //Selecionar todos os cursos
    public List<Curso> selecionarTodos() {
        return entityManager.createQuery(
                "FROM Curso p", Curso.class).getResultList();
    }    
    //Selecionar os cursos por id
    public Curso selecionarPorId(Long id) {
        return entityManager.find(Curso.class, id);
    }

    @Transactional //Exclui os cursos usando o método de selecionar por id
    public void excluir(Long id) {
         Curso curso = selecionarPorId(id);
        if (curso != null) {
            entityManager.remove(curso);
        }
    }

        @Transactional //Insere um curso ou da update se existir
    public Curso inserir(Curso curso) {
        return entityManager.merge(curso);
    }

    @Transactional //Edita um curso
    public Curso editar(Curso curso) {
        return entityManager.merge(curso);
    }
}
