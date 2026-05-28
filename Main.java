package cadastro3;
import java.util.Scanner;

    public class Main {

        public static void main(String[] args) {

            Scanner sm = new Scanner(System.in);
            Sistema sistema = new Sistema();

            int op = 0;
            while (op != 3) {

                System.out.println("\n1 - Cadastrar usuário");
                System.out.println("2 - Listar usuários");
                System.out.println("3 - Login (Se possuir cadastro)");
                System.out.println("4 - Sair!");

                op = sm.nextInt();

            if (op == 1) {
                    sistema.cadastrarUsuario();
            } else if (op == 2) {
                    sistema.listarUsuarios();
            } else if (op == 3) {
                    sistema.login();
            } else if (op == 4){
                    System.out.println("Saindo!");
                    break;
            }
                else System.out.println("Opção invalida");
        }


            sm.close();
    }
}


