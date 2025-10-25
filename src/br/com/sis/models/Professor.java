package br.com.sis.models;

public class Professor extends Pessoa{
    double salario;

    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario){
        this.salario = salario;
    }

    public Professor(int codigo, String cpf, String nome, double salario) {
        this.salario = salario;
        this.codigo = codigo;
        this.nome = nome;
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return "Professor{" +
                "salario=" + salario +
                ", codigo=" + codigo +
                ", cpf='" + cpf + '\'' +
                ", nome='" + nome + '\'' +
                '}';
    }
}
