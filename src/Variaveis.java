import java.util.Scanner;


public class Variaveis {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, digite o seu nome completo: ");
        String nome = scanner.nextLine();

        System.out.println("Agora digite o seu cpf: ");
        String cpf = scanner.nextLine();

        System.out.println("Agora digite a sua idade: ");
        int idade = scanner.nextInt();

        System.out.println("Agora digite o seu peso: ");
        double peso = scanner.nextDouble();

        System.out.println("Agora digite a sua altura: ");
        double altura = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("E por ultimo seu estado civil: ");
        String estado = scanner.nextLine();

        scanner.close();

        System.out.println("Os dados obtido foram: nome: " + nome + ", cpf: " + cpf + ", idade: " + idade + ", peso: " + peso + ", altura: " + altura + ", estado civil: " + estado);


    }
}