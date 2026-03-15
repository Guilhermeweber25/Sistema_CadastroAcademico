import java.util.Scanner;

public class Aluno extends Pessoa{
    private int id_aluno;
    private static int contador = 1;
    public Aluno(){
        super("","","",0);
        this.id_aluno = contador++;
    }

    public int getId_aluno() {
        return id_aluno;
    }

    public void setId_aluno(int id_aluno) {
        this.id_aluno = id_aluno;
    }

    Scanner read = new Scanner(System.in);

    public void CadastrarAluno(){
        System.out.println("Digite o nome do aluno: ");
        String name = read.nextLine();
        super.setNome(name);


        System.out.println("Digite seu cpf(xxx.xxx.xxx-xx): ");
        String cpf = read.nextLine();

        Boolean validar = false;
        while(!validar){
            validar = ValidarCpf(cpf);

            if(validar){
                System.out.println("CPF valido!");
                super.setCpf(cpf);
            }else {
                System.out.println("CPF invalido! Digite novamente");
                cpf = read.nextLine();
            }
        }

        System.out.println("Digite seu rg(xx.xxx.xxx-x): ");
        String rg = read.nextLine();

        Boolean validar2 = false;

        while(!validar2){
            validar2 = ValidarRg(rg);

            if(validar2){
                System.out.println("RG valido!");
                super.setRg(rg);
            }else {
                System.out.println("RG invalido! Digite novamente");
                rg = read.nextLine();
            }
        }

        System.out.println("Digite o idade do aluno: ");
        int age = read.nextInt();
        super.setIdade(age);
        read.nextLine();

    }

    public void AtualizarAluno(){
        System.out.println("Digite novo nome: ");
        String nome = read.nextLine();
        super.setNome(nome);

        System.out.println("Digite nova idade: ");
        int idade = read.nextInt();
        super.setIdade(idade);
    }

    public void DadosAluno(){
        System.out.println("-------Aluno-------");
        System.out.println("Nome do aluno: " + super.getNome());
        System.out.println("Idade do aluno: " + super.getIdade());
        System.out.println("CPF do aluno: " + super.getCpf());
        System.out.println("RG do aluno: " + super.getRg());
        System.out.println("ID do aluno: "+ getId_aluno());
    }

}
