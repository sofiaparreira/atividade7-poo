package br.com.sis.repositories;

import br.com.sis.models.Professor;

import java.util.ArrayList;
import java.util.List;

public class RepositoryProfessorImpl {
    private List<Professor> professores = new ArrayList<>();

    public Professor getProfessor(String cpf) {
        for (Professor p : professores) {
            if(p.getCpf().equals(cpf)) {
                return p;
            }
        }
        return null;
    }

    public void addProfessor(Professor p) {
        professores.add(p);
    }

    public void removeProfessor(Professor p) {
        professores.remove(p);
    }

    public List<Professor> listAll() {
        return new ArrayList<>(professores);
    }
}
