package com.maria.cursos.service;

import com.maria.cursos.dto.CursoCreateDTO;
import com.maria.cursos.dto.CursoUpdateDTO;
import com.maria.cursos.entity.Curso;
import com.maria.cursos.exception.NotFoundException;
import com.maria.cursos.repository.CursoRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository repo;

    public CursoService(CursoRepository repo) {
        this.repo = repo;
    }

    // ✅ POST /cursos
    public Curso create(CursoCreateDTO dto) {
        Curso curso = new Curso(dto.getName(), dto.getCategory(), dto.getProfessor());
        return repo.save(curso);
    }

    // ✅ GET /cursos?name=...&category=...
    public List<Curso> list(String name, String category) {
        Specification<Curso> spec = (root, query, cb) -> cb.conjunction();

        if (name != null && !name.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
        }

        if (category != null && !category.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("category")), "%" + category.toLowerCase() + "%"));
        }

        return repo.findAll(spec);
    }

    // ✅ PUT /cursos/{id} (atualiza apenas UM campo: name OU category OU professor)
    // active deve ser IGNORADO no PUT
    public Curso updatePut(Long id, CursoUpdateDTO dto) {
        Curso curso = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Curso não encontrado: " + id));

        boolean hasName = dto.getName() != null && !dto.getName().isBlank();
        boolean hasCategory = dto.getCategory() != null && !dto.getCategory().isBlank();
        boolean hasProfessor = dto.getProfessor() != null && !dto.getProfessor().isBlank();

        int count = (hasName ? 1 : 0) + (hasCategory ? 1 : 0) + (hasProfessor ? 1 : 0);

        if (count == 0) {
            throw new IllegalArgumentException("Envie pelo menos um campo: name, category ou professor.");
        }

        // Se o curso pediu “um dos campos”, então só 1 por vez:
        if (count > 1) {
            throw new IllegalArgumentException("Envie apenas UM campo por vez (name OU category OU professor).");
        }

        if (hasName) {
            curso.setName(dto.getName());
        }
        if (hasCategory) {
            curso.setCategory(dto.getCategory());
        }
        if (hasProfessor) {
            curso.setProfessor(dto.getProfessor());
        }

        // dto.getActive() é ignorado de propósito (regra)
        return repo.save(curso);
    }

    // ✅ DELETE /cursos/{id}
    public void delete(Long id) {
        Curso curso = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Curso não encontrado: " + id));
        repo.delete(curso);
    }

    // ✅ PATCH /cursos/{id}/active  (toggle)
    public Curso toggleActive(Long id) {
        Curso curso = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Curso não encontrado: " + id));

        curso.setActive(!Boolean.TRUE.equals(curso.getActive()));
        return repo.save(curso);
    }
}

