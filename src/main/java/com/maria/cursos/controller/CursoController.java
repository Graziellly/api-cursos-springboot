package com.maria.cursos.controller;

import com.maria.cursos.dto.CursoCreateDTO;
import com.maria.cursos.dto.CursoUpdateDTO;
import com.maria.cursos.entity.Curso;
import com.maria.cursos.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService service;

    public CursoController(CursoService service) {
        this.service = service;
    }

    // ✅ POST /cursos
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Curso create(@Valid @RequestBody CursoCreateDTO dto) {
        return service.create(dto);
    }

    // ✅ GET /cursos?name=...&category=...
    @GetMapping
    public List<Curso> list(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category
    ) {
        return service.list(name, category);
    }

    // ✅ PUT /cursos/{id}
    @PutMapping("/{id}")
    public Curso update(@PathVariable Long id, @RequestBody CursoUpdateDTO dto) {
        return service.updatePut(id, dto);
    }

    // ✅ DELETE /cursos/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // ✅ PATCH /cursos/{id}/active
    @PatchMapping("/{id}/active")
    public Curso toggleActive(@PathVariable Long id) {
        return service.toggleActive(id);
    }
}
