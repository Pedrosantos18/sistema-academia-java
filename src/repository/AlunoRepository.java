package repository;

import model.Aluno;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AlunoRepository {

    private List<Aluno> alunos = new ArrayList<>();

    public void salvar(Aluno aluno) {
        alunos.add(aluno);
    }

    public List<Aluno> listarTodos() {
        return alunos;
    }

    public Optional<Aluno> buscarPorId(Integer id) {
        return alunos.stream().filter(a -> a.getId().equals(id)).findFirst();
    }

    public void remover(Integer id) {
        alunos.removeIf(a -> a.getId().equals(id));
    }
}
