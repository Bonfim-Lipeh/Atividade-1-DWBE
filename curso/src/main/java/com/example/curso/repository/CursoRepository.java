package com.example.curso.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.curso.model.Curso;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
public class CursoRepository {
    
@Autowired
private EntityManager entityManager;

@Transactional
public Curso inserir(Curso curso){

    entityManager.merge(curso);
    return curso;
}

@Transactional
public Curso editar(Curso curso){
    entityManager.merge(curso);
    return curso;
}

@Transactional
public void excluir(Long id){
    Curso curso = entityManager.find(Curso.class, id);
    entityManager.remove(curso);
}

public List<Curso>selecionarTodos(){
    return entityManager.createQuery("from Curso", Curso.class).getResultList();

}

public Curso selecionarPorId(Long id){
    return entityManager.find(Curso.class, id);
}
}