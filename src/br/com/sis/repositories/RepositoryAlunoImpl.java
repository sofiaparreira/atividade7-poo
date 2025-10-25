package br.com.sis.repositories;
import br.com.sis.interfaces.IRepository;
import br.com.sis.models.Aluno;
import java.util.ArrayList;
import java.util.List;


// CRUD
public class RepositoryAlunoImpl implements IRepository {
    private List<Aluno> alunos = new ArrayList<>();
    private int proximoCodigo = 1;

    @Override
    public int getIdSequencial() {
        return proximoCodigo;
    }

    @Override
    public int getTotalItens() {
        return alunos.size();
    }

    public Aluno getAluno(String cpf) {
        for (Aluno a : alunos) {
            if(a.getCpf().equals(cpf)) {
                return a;
            }
        }
        return null;
    }

    public void addAluno(Aluno a) {
        if (a.getCodigo() == 0) {
            a.setCodigo(proximoCodigo);
        }
        proximoCodigo++;
        alunos.add(a);
    }


    public void removeAluno(Aluno a) {
        alunos.remove(a);
    }

    public List<Aluno> listAll() {
        return new ArrayList<>(alunos);
    }
}
