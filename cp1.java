import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira seu Nome Completo");
        String nomeCompleto = scanner.nextLine();
        nomeCompleto = nomeCompleto.trim();

        String primeiroNome = nomeCompleto.split(" ")[0];
        System.out.println("bem vindo(a) " + primeiroNome);
        System.out.println("crie uma senha forte");
        String senhaForte = scanner.nextLine();
        boolean isSenhaForte = senhaForte.matches("^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\\\-_+=?><]).{8,}$");
        while (!isSenhaForte) {
            System.out.println("Senha Invalida, Tente Novamente");
            senhaForte = scanner.nextLine();
            isSenhaForte = senhaForte.matches("^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\\\-_+=?><]).{8,}$");
        }
        boolean acessoPermitido = false;
        String senhaDigitada;
        for (int i = 1; i <= 3; i++){
            System.out.println("Insira Sua Senha");
            senhaDigitada = scanner.nextLine();
            if (senhaForte.equals(senhaDigitada)){
                System.out.println("Senha Valida");
                acessoPermitido = true;
                break;
            }
            else {
                System.out.println("Senha Invalida");
                if (i == 3){
                    System.out.println("Acesso Bloqueado");
                    acessoPermitido = false;
                    break;
                }
            }

        }

        double valorSaque = 0.0;
        double saldo = 0.0;
        int escolhaUsuario = 0;
        while (acessoPermitido && escolhaUsuario != 4) {
            System.out.println("opção 1 - consultar saldo\nopção 2 - depositar\nopção 3 - fazer saque\n opção 4 - sair ");
            escolhaUsuario = scanner.nextInt();
            if (escolhaUsuario == 1) {
                System.out.println(saldo);}
            else if (escolhaUsuario == 2) {
                System.out.println("Depositar");
                System.out.println("quanto o usuario deseja depositar");
                saldo = saldo + scanner.nextDouble();}
            else if((escolhaUsuario == 3)){
                System.out.println("quanto deseja sacar");
                valorSaque = scanner.nextDouble();
                if (valorSaque > saldo){
                    System.out.println("valor maior do que o disponivel para saque");
                }else {
                     saldo = saldo - valorSaque;
                    System.out.println(saldo);
                    System.out.println("valor sacado com sucesso");
                }

            }

        }



        scanner.close();

    }


}