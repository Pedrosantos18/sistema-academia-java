package model;

import java.time.LocalDate;
import java.time.YearMonth;

public class Pagamento {

    private Integer id;
    private LocalDate dataPagamento;
    private Double valor;
    private FormaPagamento formaPagamento;
    private YearMonth mesReferencia;
    private Aluno aluno;

    public Pagamento(Integer id, LocalDate dataPagamento, Double valor, FormaPagamento formaPagamento, YearMonth mesReferencia, Aluno aluno) {
        this.id = id;
        this.dataPagamento = dataPagamento;
        this.valor = valor;
        this.formaPagamento = formaPagamento;
        this.mesReferencia = mesReferencia;
        this.aluno = aluno;
    }

    public Integer getId() {
        return id;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public YearMonth getMesReferencia() {
        return mesReferencia;
    }

    public void setMesReferencia(YearMonth mesReferencia) {
        this.mesReferencia = mesReferencia;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public void confirmar() {
        aluno.ativar();
    }

    public void estornar() {
        aluno.tornarInadimplente();
    }

    public boolean refereAoMesAtual() {
        return mesReferencia.equals(YearMonth.now());
    }
}
