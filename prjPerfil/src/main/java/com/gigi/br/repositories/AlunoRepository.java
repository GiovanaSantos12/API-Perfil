package com.gigi.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gigi.br.entities.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long>{

}