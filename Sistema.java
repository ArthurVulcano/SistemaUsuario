package cadastro3;

import java.util.Scanner;



public class Sistema {

    private final Usuario[] usuarios = new Usuario[5];
    private int qtdUsuarios = 0;

    public void cadastrarUsuario() {


        if (qtdUsuarios >= usuarios.length) {
            System.out.println("Limite de usuários atingido!");
            return;
        }


        Usuario us = new Usuario();

        us.setCpf();
        us.setNome();
        us.setSenha();

        usuarios[qtdUsuarios] = us;
        qtdUsuarios++;

        System.out.println("Usuário cadastrado!");
    }


    public void listarUsuarios() {

        if (qtdUsuarios == 0) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        for (int i = 0; i < qtdUsuarios; i++) {
            usuarios[i].mostrarDados();
            System.out.println("----------------");
        }
    }


    public void login(){
        Scanner sm = new Scanner(System.in);
        System.out.println("Digite seu CPF");
        String verificacaoCpf = sm.next();
        System.out.println("Digite sua Senha");
        String verificacaoSenha = sm.next();
        for (int i = 0; i < qtdUsuarios; i++){
            if (usuarios[i].getCpf().equals(verificacaoCpf)
                    && usuarios[i].getSenha().equals(verificacaoSenha)){

                System.out.println("Login realizado com sucesso, bem vindo: "
                        + usuarios[i].getNome() );
                break;
            }else System.out.println("CPF ou senha incorretos ou usuario inexistente!");
        }


    }
}