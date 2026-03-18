package com.example.curso;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.curso.model.Aluno;
import com.example.curso.model.Curso;
import com.example.curso.repository.AlunoRepository;
import com.example.curso.repository.CursoRepository;

@Component
public class TesteConsole implements CommandLineRunner {

    @Autowired
    private CursoRepository cursoRepo;

    @Autowired 
    private AlunoRepository alunoRepo;

    @Override
    public void run(String... args){

        Curso c1 = new Curso();
        c1.setNome("ADS");

        Curso c2 = new Curso();
        c2.setNome("Engenharia");

        cursoRepo.inserir(c1);
        cursoRepo.inserir(c2);

        Aluno a1 = new Aluno();
        a1.setNome("Felipe");
        a1.setCurso(c1);

        Aluno a2 = new Aluno();
        a2.setNome("Rafael");
        a2.setCurso(c2);

        alunoRepo.inserir(a1);
        alunoRepo.inserir(a2);

System.out.println("Cursos: ");

cursoRepo.selecionarTodos().forEach(System.out::println);
System.out.println("Alunos:");
alunoRepo.selecionarTodos(). forEach(System.out::println);
    }

} 
    
