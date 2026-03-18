package com.example.curso.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.curso.model.Aluno;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;


@Repository
public class AlunoRepository{

    @Autowired
    private EntityManager entityManager;

    @Transactional
    public Aluno inserir(Aluno aluno){
        entityManager.merge(aluno);
        return aluno;
    }

    @Transactional 
    public Aluno editar (Aluno aluno){
    entityManager.merge(aluno);
    return aluno;
    }

    @Transactional 
    public void excluir (Long id){
        Aluno aluno = entityManager.find(Aluno.class, id);
        entityManager.remove(aluno);
    }

    public List<Aluno> selecionarTodos(){
        return entityManager.createQuery("from Aluno", Aluno.class).getResultList();
    }

    public Aluno selecionarPorId(Long id){
        return entityManager.find(Aluno.class, id);
    }

}

   

