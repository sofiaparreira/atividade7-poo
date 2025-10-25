package br.com.sis.controllers;

import br.com.sis.models.Aluno;
import br.com.sis.services.AlunoServiceImpl;

import javax.swing.*;

public class ControllerAluno {
    private boolean controleLoop = true;


    public int exibirMenuAluno(int alunosCadastrados){
        String titulo = ":: Menu Alunos ::";
        String mensagem = String.format(
                "Alunos Cadastrados: " + alunosCadastrados + "\n \n \n \n" +
                        "Selecione uma opção:"
        );
        String[] op = {"Cadastrar", "Remover", "Listar", "Pesquisar", "Voltar"};
        return JOptionPane.showOptionDialog(null, mensagem, titulo, JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, op, op[0]);
    }


    public void menu(AlunoServiceImpl alunoService) {
        while (this.controleLoop) {
            int opMenuAluno = exibirMenuAluno(alunoService.getTotalItens());
            switch (opMenuAluno) {
                case 0:
                    cadastrarAluno(alunoService);
                    break;
            }
        }
    }


    public void cadastrarAluno(AlunoServiceImpl alunoService) {
        JTextField nome = new JTextField();
        JTextField cpf = new JTextField();
        JTextField nota = new JTextField();

        Object[] inputs = {
                "Digite o nome do aluno: ", nome,
                "Digite o CPF do aluno: ", cpf,
                "Digite a nota do aluno: ", nota
        };
        int result = JOptionPane.showConfirmDialog(null, inputs, "Cadastrar Aluno", JOptionPane.OK_CANCEL_OPTION);
        Aluno novoAluno = null;
        if (result == JOptionPane.OK_OPTION) {
            novoAluno = new Aluno();
            novoAluno.setNome(nome.getText().trim());
            novoAluno.setCpf(cpf.getText().trim());

            if (!nota.getText().trim().isEmpty()) {
                novoAluno.setNota(Double.parseDouble(nota.getText()));
            } else {
                novoAluno.setNota(0.0);
            }
        }

        try {
            alunoService.add(novoAluno);
        } catch (IllegalAccessError e) {
            JOptionPane.showMessageDialog(null, "Falha no cadastro: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro inesperado ao salvar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);        }

    }
}
