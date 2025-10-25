package br.com.sis.services;

import br.com.sis.models.Professor;
import br.com.sis.repositories.RepositoryProfessorImpl;

import java.util.List;

public class ProfessorServiceImpl {
    private RepositoryProfessorImpl repositoryProfessor;

    public Professor getProfessor(String cpf) {
        return repositoryProfessor.getProfessor(cpf);
    }

    public List<Professor> getAllProfessores() {
        return repositoryProfessor.listAll();
    }
}
