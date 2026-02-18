package com.maria.cursos.dto;

import jakarta.validation.constraints.NotBlank;

public class CursoCreateDTO {

    @NotBlank(message = "O nome do curso é obrigatório")
    private String name;

    @NotBlank(message = "A categoria é obrigatória")
    private String category;

    @NotBlank(message = "O professor é obrigatório")
    private String professor;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getProfessor() {
        return professor;
    }

    public void setProfessor(String professor) {
        this.professor = professor;
    }
}
