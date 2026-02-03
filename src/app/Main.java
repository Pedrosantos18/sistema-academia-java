package app;

import model.Aluno;
import model.FormaPagamento;
import model.StatusAluno;
import repository.AlunoRepository;
import service.AcademiaService;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AlunoRepository alunoRepository = new AlunoRepository();
        AcademiaService service = new AcademiaService(alunoRepository);
        int opcao;

        do {
            System.out.println("\n SISTEMA DE ACADEMIA");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Registrar pagamento");
            System.out.println("4 - Registrar presença");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();

                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    Aluno aluno = new Aluno(id, nome, cpf, telefone, email, LocalDate.now(), StatusAluno.INADIMPLENTE);

                    service.cadastrarAluno(aluno);
                    System.out.println("Aluno cadastrado!");
                }

                case 2 -> {
                service.listarAlunos()
                        .forEach(a -> System.out.println(a.getId() + " - " + a.getNome() +  " - " + a.getStatusAluno()
                        ));
                }

                case 3 -> {
                    System.out.print("ID do aluno: ");
                    int idAluno = sc.nextInt();

                    Aluno aluno = alunoRepository.buscarPorId(idAluno)
                            .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

                    System.out.print("Valor pago: ");
                    double valor = sc.nextDouble();

                    System.out.println("Forma pagamento: 1 PIX | 2 CARTAO | 3 DINHEIRO");
                    int forma = sc.nextInt();

                    FormaPagamento formaPagamento = switch (forma) {
                        case 1 -> FormaPagamento.PIX;
                        case 2 -> FormaPagamento.CARTAO;
                        case 3 -> FormaPagamento.DINHEIRO;
                        default -> FormaPagamento.PIX;
                    };

                    service.registrarPagamento(aluno, valor, formaPagamento);
                    System.out.println("Pagamento registrado - aluno ativo!");
                }

                case 4 -> {
                    System.out.print("ID do aluno: ");
                    int idAluno = sc.nextInt();

                    Aluno aluno = alunoRepository.buscarPorId(idAluno)
                            .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

                    service.registrarPresenca(aluno);
                    System.out.println("Presença registrada!");
                }
            }

        } while (opcao != 0);

        System.out.println("Sistema encerrado.");
    }
}
