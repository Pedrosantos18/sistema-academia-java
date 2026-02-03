package service;

import model.*;
import repository.AlunoRepository;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class AcademiaService {

    private AlunoRepository alunoRepository;
    private List<Pagamento> pagamentos = new ArrayList<>();
    private List<Presenca> presencas = new ArrayList<>();

    public AcademiaService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    // 📌 Cadastro de aluno
    public void cadastrarAluno(Aluno aluno) {
        alunoRepository.salvar(aluno);
    }

    // 💳 Registrar pagamento
    public void registrarPagamento(Aluno aluno, double valor, FormaPagamento formaPagamento) {

        Pagamento pagamento = new Pagamento(pagamentos.size() + 1, LocalDate.now(), valor, formaPagamento, YearMonth.now(), aluno);

        pagamento.confirmar();
        pagamentos.add(pagamento);
    }

    // 🏋 Registrar presença (só aluno ativo)
    public void registrarPresenca(Aluno aluno) {

        if (!aluno.estaAtivo()) {
            throw new RuntimeException("Aluno inadimplente ou cancelado!");
        }

        Presenca presenca = new Presenca(
                presencas.size() + 1,
                LocalDate.now(),
                aluno
        );

        presencas.add(presenca);
    }

    // 📊 Consultas úteis

    public List<Aluno> listarAlunos() {
        return alunoRepository.listarTodos();
    }

    public List<Pagamento> listarPagamentos() {
        return pagamentos;
    }

    public List<Presenca> listarPresencas() {
        return presencas;
    }
}