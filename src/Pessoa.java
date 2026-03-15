import java.util.regex.Pattern;

public class Pessoa {
   private String nome;
   private String cpf;
   private String rg;
   private int idade;

    public Pessoa(String nome, String cpf, String rg, int idade) {
        this.nome = nome;
        this.cpf = cpf;
        this.rg = rg;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public static boolean ValidarCpf(String cpf) {
        return Pattern.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}",cpf);
    }

    public static boolean ValidarRg(String rg){
        return Pattern.matches("\\d{2}\\.\\d{3}\\.\\d{3}-\\d", rg);
    }

}
