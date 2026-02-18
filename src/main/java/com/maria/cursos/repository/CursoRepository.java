package com.maria.cursos.repository;

import com.maria.cursos.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CursoRepository
        extends JpaRepository<Curso, Long>,
                JpaSpecificationExecutor<Curso> {
}
