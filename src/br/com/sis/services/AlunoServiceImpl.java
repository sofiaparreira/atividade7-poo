package br.com.sis.services;
import br.com.sis.interfaces.IService;
import br.com.sis.models.Aluno;
import br.com.sis.repositories.RepositoryAlunoImpl;

import java.util.List;

// RESPONSÁVEL PELA REGRA DE NEGÓCIO E VALIDAÇÕES
public class AlunoServiceImpl implements IService<Aluno> {

    private RepositoryAlunoImpl repositoryAluno;

    public AlunoServiceImpl(RepositoryAlunoImpl repositoryAluno) {
        this.repositoryAluno = repositoryAluno;
    }


    @Override
    public void add(Aluno novoAluno) {
        if(novoAluno.getCpf() == null || novoAluno.getCpf().length() != 11) {
            throw new IllegalArgumentException("CPF inválido ou incompleto.");
        }
        Aluno alunoExistente = repositoryAluno.getAluno(novoAluno.getCpf());
        if(alunoExistente != null) {
            throw new IllegalArgumentException("Já existe um aluno cadastrado com esse CPF.");
        }

        if(novoAluno.getNota() < 0 || novoAluno.getNota() > 100) {
            throw new IllegalArgumentException("Nota inválida: O valor precisa ser entre 0 e 100.");
        }

        repositoryAluno.addAluno(novoAluno);

        System.out.println("LOG: Cadastro de Aluno com Código " + novoAluno.getCodigo() + " concluído.");    }


    @Override
    public void remove() {

    }

    @Override
    public int getTotalItens() {
        return repositoryAluno.getTotalItens();
    }

    public Aluno getAluno(String cpf) {
        return repositoryAluno.getAluno(cpf);
    }

    public List<Aluno> getAllAlunos() {
        return repositoryAluno.listAll();
    }

    public void getResultadoAluno() {

    }
}
