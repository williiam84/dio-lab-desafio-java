import java.util.Scanner;

public class ContaTerminal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String numeroAgencia;
        double saldo = 237.48;

        while (true) {
            System.out.print("Digite o número da agência: ");
            numeroAgencia = scanner.nextLine();

            System.out.println("Agência informada: " + numeroAgencia);
            if (numeroAgencia.trim().isEmpty()) {
                System.out.println("digite novamente!");
                continue;
            }else if (numeroAgencia.equals("067-8")) {
                System.out.println("digite novamente!");
                continue;
            }
            break;
        }

        String nome;
        while (true) {
            System.out.println("Digite seu nome: ");
            nome = scanner.nextLine();

            if (nome.trim().isEmpty()) {
                System.out.println("digite novamente!");
                continue;
            }
            break;
        }

        int numero;

        while (true) {
            System.out.println("Digite o numero:");
            numero = scanner.nextInt();
            scanner.nextLine();

            if (numero <= 0 && numero != 1021) {
                System.out.println("digite novamente!");
                continue;
            }
            break;
        }

        System.out.println("Olá, " + nome + "obrigado por criar uma conta em nosso banco, sua agencia é: " + numeroAgencia + "sua conta é: " + numero + "seu saldo é de: " + saldo);
    }
}