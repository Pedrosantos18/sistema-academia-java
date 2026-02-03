package model;

public class Plano {

    private Integer id;
    private String nome;
    private Double valorMensal;
    private Integer duracaoMeses;

    public Plano(Integer id, String nome, Double valorMensal, Integer duracaoMeses) {
        this.id = id;
        this.nome = nome;
        this.valorMensal = valorMensal;
        this.duracaoMeses = duracaoMeses;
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

    public Double getValorMensal() {
        return valorMensal;
    }

    public void setValorMensal(Double valorMensal) {
        this.valorMensal = valorMensal;
    }

    public Integer getDuracaoMeses() {
        return duracaoMeses;
    }

    public void setDuracaoMeses(Integer duracaoMeses) {
        this.duracaoMeses = duracaoMeses;
    }

    public double calcularValorTotal() {
        return valorMensal * duracaoMeses;
    }
}
