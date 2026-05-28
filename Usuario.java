package cadastro3;

import java.util.Scanner;

public class Usuario {

    private String cpf;
    private String senha;
    private String nome;

    Scanner sm = new Scanner(System.in);

    public void setCpf() {

        System.out.println("Digite seu CPF");

        String cpf1 = sm.next();

        while (!cpf1.matches("\\d{11}")) {

            System.out.println("Digite seu CPF novamente! (Necessario ter 11 caracteres!)");

            cpf1 = sm.next();
        }
        this.cpf = cpf1;

        System.out.println("CPF cadastrado\n");
        sm.nextLine();
    }


    public void setNome() {

        System.out.println("Digite seu nome !\n");
        String nome1 = sm.nextLine().trim();

        while (nome1.length() < 6 || !nome1.matches("[a-zA-ZÀ-ÿ ]+")) {
            System.out.println("Digite novamente");
            nome1 = sm.nextLine().trim();
        }

        this.nome = nome1;
        System.out.println("Nome aceito");


    }


    public void setSenha() {
        System.out.println("Cadastre Sua senha");
        String senha1 = sm.next();
        while (!senha1.matches("^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$")) {
            System.out.println("A senha deve conter cararceteres especiais, " +
                    "com no minimo 8 caracteres e pelo menos um numero e uma letra maiuscula");

            senha1 = sm.next().trim();

        }
        this.senha = senha1;
        sm.close();
    }

    public void mostrarDados() {
        System.out.println("==Usuario Cadastrado==");
        System.out.println();
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Senha: " + " ******");
    }

    //getters feitos para verificação de Usuario no login! favor não mudar...
    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getSenha() {
        return senha;
    }

}