package model;

import java.time.LocalDate;

public class Aluno {

    private Integer id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private LocalDate dataCadastro;
    private StatusAluno statusAluno;

    public Aluno(Integer id, String nome, String cpf, String telefone, String email, LocalDate dataCadastro, StatusAluno statusAluno) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
        this.dataCadastro = dataCadastro;
        this.statusAluno = statusAluno;
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public StatusAluno getStatusAluno() {
        return statusAluno;
    }

    public void setStatusAluno(StatusAluno statusAluno) {
        this.statusAluno = statusAluno;
    }

    public boolean estaAtivo() {
       return this.statusAluno == StatusAluno.ATIVO;
    }

    public void ativar() {
        this.statusAluno = StatusAluno.ATIVO;
    }

    public void inativar() {
        this.statusAluno = StatusAluno.CANCELADO;
    }

    public void tornarInadimplente() {
        this.statusAluno = StatusAluno.INADIMPLENTE;
    }
}
