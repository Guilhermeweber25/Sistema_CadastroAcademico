import java.util.Scanner;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        ArrayList<Aluno> alunos = new ArrayList<>();
        ArrayList<Professor> professores = new ArrayList<>();

        String opcao = "s";

        while (opcao.equalsIgnoreCase("S")) {

            System.out.println("1 - cadastrar usuario");
            System.out.println("2 - Mostrar Usuarios cadastrados");
            System.out.println("3 - Atualizar cadastro de usuarios");
            System.out.println("4 - Deletar Usuarios cadastrados");
            System.out.println("Selecione uma opcao: ");

            int escolha = read.nextInt();

            if (escolha == 1) {
                String opcaoCadastro = "S";
                while (opcaoCadastro.equalsIgnoreCase("S")) {

                    System.out.println("------SELECIONE QUAL TIPO DE USUARIO------");
                    System.out.println("1 - Cadastrar Aluno");
                    System.out.println("2 - Cadastrar Professor");
                    int option = read.nextInt();

                    if (option == 1) {

                        Aluno alunoNovo = new Aluno();

                        alunoNovo.CadastrarAluno();

                        alunos.add(alunoNovo);

                        for (Aluno aluno: alunos){
                            aluno.DadosAluno();
                        }

                    }else if (option == 2) {

                        Professor professorNovo = new Professor();

                        professorNovo.CadastrarProfessor();

                        professores.add(professorNovo);

                        for (Professor professor: professores){
                            professor.DadosProfessor();
                        }

                    }else{
                        System.out.println("Opcao invalida!");
                    }
                    System.out.println("Deseja continuar cadastrando? (S/N)");
                    opcaoCadastro = read.next();
                }

            } else if (escolha == 2) {

                String opcaoListar = "s";

                while (opcaoListar.equalsIgnoreCase("S")) {

                    System.out.println("------USUARIOS CADASTRADOS------");
                    System.out.println("1 - Listar Alunos");
                    System.out.println("2 - Listar Professores");
                    System.out.println("3 - Listar todos os usuarios");
                    System.out.println("ESCOLHA UMA OPCAO DE FILTRO: ");
                    int option2 = read.nextInt();

                    if (option2 == 1) {

                        for (Aluno aluno: alunos) {
                            aluno.DadosAluno();
                        }
                    } else if (option2 == 2) {

                        for (Professor professor : professores) {
                            professor.DadosProfessor();
                        }
                    } else if (option2 == 3) {

                        for (Aluno aluno: alunos) {
                            aluno.DadosAluno();
                        }

                        for (Professor professor : professores) {
                            professor.DadosProfessor();
                        }

                    }else{
                        System.out.println("Opcao invalida!");
                    }
                    System.out.println("Deseja continuar Listando usuarios? (S/N)");
                    opcaoListar = read.next();
                }

            } else if (escolha == 3) {

                String opcaoAtualizar = "s";

                while (opcaoAtualizar.equalsIgnoreCase("S")) {

                    System.out.println("------SELECIONE O TIPO  DE USUARIO PARA ATUALIZAR------");
                    System.out.println("1 - Atualizar Aluno");
                    System.out.println("2 - Atualizar Professor");
                    System.out.println("ESCOLHA UMA OPCAO DE FILTRO: ");
                    int option3 = read.nextInt();

                    if (option3 == 1) {
                        System.out.println("------Alunos cadastrados------");

                        for (Aluno aluno: alunos){
                            aluno.DadosAluno();
                        }
                        boolean encontrado = false;
                        System.out.println("Digite o ID do usuario:");
                        int idAluno = read.nextInt();

                        for (Aluno aluno : alunos){
                            if (aluno.getId_aluno() == idAluno){
                                aluno.AtualizarAluno();
                                System.out.println("Usuario atualizado com sucesso!");
                                encontrado = true;
                                break;
                            }
                        }

                        if (encontrado == false){
                            System.out.println("ID de aluno inválido!");
                        }

                    }else if (option3 == 2) {
                        System.out.println("------Professores cadastrados------");

                        for (Professor professor: professores){
                            professor.DadosProfessor();
                        }
                        boolean encontrado = false;

                        System.out.println("Digite o ID do usuario:");
                        int idProfessor = read.nextInt();

                        for (Professor professor : professores){
                            if (professor.getId_professor() == idProfessor){
                                professor.AtualizarProfessor();
                                System.out.println("Usuario atualizado com sucesso!");
                                encontrado = true;
                                break;
                            }
                        }

                        if (!encontrado){
                            System.out.println("ID de Professor inválido!");
                        }

                    }else{

                        System.out.println("Opcao invalida!");

                    }

                    System.out.println("Deseja continuar atualizando usuarios? (S/N)");
                    opcaoAtualizar = read.next();

                }


            } else if (escolha == 4) {
                String opcaoDeletar = "s";
                while (opcaoDeletar.equalsIgnoreCase("S")) {
                    System.out.println("------DELETAR USUARIO------");
                    System.out.println("1 - Deletar Aluno");
                    System.out.println("2 - Deletar Professor");
                    System.out.println("ESCOLHA UMA OPCAO DE FILTRO: ");
                    int option4 = read.nextInt();

                    if (option4 == 1) {
                        System.out.println("------ALUNOS CADASTRADOS------");
                        for (Aluno aluno: alunos){
                            aluno.DadosAluno();
                        }

                        boolean encontrado = false;
                        System.out.println("Digite o ID do usuario: ");
                        int idAluno = read.nextInt();

                        for (int  i = 0; i < alunos.size(); i++){
                            if (alunos.get(i).getId_aluno() == idAluno){
                                alunos.remove(i);
                                System.out.println("Usuario removido!");
                                encontrado = true;
                                break;
                            }
                        }
                        if (!encontrado){
                            System.out.println("ID DE ALUNO NÃO EXISTE!");
                        }

                    }else if (option4 == 2) {

                        System.out.println("------PROFESSORES CADASTRADOS------");
                        for (Professor professor: professores){
                            professor.DadosProfessor();
                        }

                        boolean encontrado = false;
                        System.out.println("Digite o ID do Professor: ");
                        int idProfessor = read.nextInt();

                        for (int i = 0; i < professores.size(); i++){
                            if (professores.get(i).getId_professor() == idProfessor){
                                professores.remove(i);
                                System.out.println("Usuario removido!");
                                encontrado = true;
                                break;
                            }
                        }
                        if (!encontrado){
                            System.out.println("ID DE PROFESSOR NÃO EXISTE!");
                        }

                    }else{
                        System.out.println("Opcao invalida!");
                    }
                    System.out.println("Deseja continuar deletando usuarios? (S/N)");
                    opcaoDeletar = read.next();
                }

            }else {
                System.out.println("opcao invalida!");
            }

            System.out.println("Deseja continuar? (S/N)");
            opcao = read.next();
        }
        System.out.println("Programa finalizado!");
    }
}