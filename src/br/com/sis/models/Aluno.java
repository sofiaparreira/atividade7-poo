package br.com.sis.models;

public class Aluno extends Pessoa {
    double nota;

    public double getNota() {
        return nota;
    }

    public void setNota(double nota){
        this.nota = nota;
    }

    public Aluno(int codigo, String cpf, String nome, double nota) {
        this.codigo = codigo;
        this.cpf = cpf;
        this.nome = nome;
        this.nota = nota;
    }

    public Aluno() {

    }

    @Override
    public String toString() {
        return "Aluno{" +
                "nota=" + nota +
                ", codigo=" + codigo +
                ", cpf='" + cpf + '\'' +
                ", nome='" + nome + '\'' +
                '}';
    }
}
