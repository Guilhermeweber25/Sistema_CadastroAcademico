import java.util.Scanner;

public class Professor extends Pessoa{
    private int Id_professor;
    private static int contador1 = 1;
    public Professor(){
        super("","","",0);
        Id_professor = contador1++;
    }

    public int getId_professor() {
        return Id_professor;
    }

    public void setId_professor(int id_professor) {
        Id_professor = id_professor;
    }

    Scanner input = new Scanner(System.in);

    public void CadastrarProfessor(){
        System.out.println("Digite seu nome: ");
        String nome = input.nextLine();
        super.setNome(nome);

        System.out.println("Digite seu cpf(xxx.xxx.xxx-xx): ");
        String cpf = input.nextLine();

        Boolean validar = false;
        while(!validar){
            validar = ValidarCpf(cpf);

            if(validar){
                System.out.println("CPF valido!");
                super.setCpf(cpf);
            }else {
                System.out.println("CPF invalido! Digite novamente");
                cpf = input.nextLine();
            }
        }

        System.out.println("Digite seu rg(xx.xxx.xxx-x): ");
        String rg = input.nextLine();

        Boolean validar2 = false;

        while(!validar2){
            validar2 = ValidarRg(rg);

            if(validar2){
                System.out.println("RG valido!");
                super.setRg(rg);
            }else {
                System.out.println("RG invalido! Digite novamente");
                rg = input.nextLine();
            }
        }

        System.out.println("Digite sua idade: ");
        int idade = input.nextInt();
        super.setIdade(idade);

    }

    public void AtualizarProfessor(){
        System.out.println("Digite novo nome: ");
        String nome = input.nextLine();
        super.setNome(nome);

        System.out.println("Digite nova idade: ");
        int idade = input.nextInt();
        super.setIdade(idade);
    }

    public void DadosProfessor(){
        System.out.println("-------Professor-------");
        System.out.println("Nome: " + super.getNome());
        System.out.println("Cpf: " + super.getCpf());
        System.out.println("Rg: " + super.getRg());
        System.out.println("Idade: " + super.getIdade());
        System.out.println("ID: "+getId_professor());
    }

}
