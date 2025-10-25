package br.com.sis;

import br.com.sis.controllers.ControllerAluno;
import br.com.sis.repositories.RepositoryAlunoImpl;
import br.com.sis.services.AlunoServiceImpl;
import br.com.sis.services.ProfessorServiceImpl;
import javax.swing.*;

public class Aplicacao {

    private boolean controleLoop = true;
    private ProfessorServiceImpl professorService;
    private AlunoServiceImpl alunoService;

    private ControllerAluno controllerAluno = new ControllerAluno();


    public Aplicacao(AlunoServiceImpl alunoService, ProfessorServiceImpl professorService) {
        this.alunoService = alunoService;
        this.professorService = professorService;
    }

    public void menuPrincipal() {
        int opMenuPrincipal;

        while (this.controleLoop) {

            int totalAlunos = alunoService.getTotalItens();
            int totalProfessores = 0;

            opMenuPrincipal = exibirMenuPrincipal(totalAlunos, totalProfessores);

            switch (opMenuPrincipal) {
                case 0: // Alunos
                    controllerAluno.menu(alunoService);
                    break;
                case 3: // Salário professor
                    this.controleLoop = false;
                    break;
                case JOptionPane.CLOSED_OPTION:
                    this.controleLoop = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opção em desenvolvimento.");
                    break;
            }
        }
    }

    // Método Estático de Exibição de Menu Principal
    public static int exibirMenuPrincipal(int totalAlunos, int totalProfessores) {
        String titulo = "Sistema POO";
        String mensagem = String.format(
                "---------- Menu Principal Sistema ----------\n" +
                        "Dados: \n" +
                        "Alunos: " + totalAlunos + "\n" +
                        "Professores: " +  totalProfessores + "\n \n \n" +
                        "---------- Menu Principal Sistema ---------- \n"
        );
        String[] op = {"Alunos", "Professores", "Situação do Aluno", "Salario Professor"};
        return JOptionPane.showOptionDialog(null, mensagem, titulo, JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, op, op[0]);
    }


    public static void main(String[] args) {


        RepositoryAlunoImpl repositoryAluno = new RepositoryAlunoImpl();

        AlunoServiceImpl alunoService = new AlunoServiceImpl(repositoryAluno);
        ProfessorServiceImpl professorService = null;

        Aplicacao app = new Aplicacao(alunoService, professorService);

        app.menuPrincipal();

        JOptionPane.showMessageDialog(null, "Fechando o Sistema...");
        System.exit(0);
    }
}