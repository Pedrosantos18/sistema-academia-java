package model;

import java.time.LocalDate;

public class Presenca {

    private Integer id;
    private LocalDate data;
    private Aluno aluno;

    public Presenca(Integer id, LocalDate data, Aluno aluno) {
        this.id = id;
        this.data = data;
        this.aluno = aluno;
    }

    public Integer getId() {
        return id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }
}
