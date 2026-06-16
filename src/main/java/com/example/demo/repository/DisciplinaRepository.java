package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Disciplina;

public interface DisciplinaRepository
        extends JpaRepository<Disciplina, Long> {

}