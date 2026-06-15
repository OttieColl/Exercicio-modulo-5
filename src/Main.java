import java.util.Scanner;

public class Main {
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("""
                Olá! Para continuarmos precisaremos de alguns de seus dados:
                
                Nome:\s""");
        String nome = scanner.nextLine();

        System.out.print("\nCPF: ");
        String cpf = scanner.nextLine();

        System.out.print("\nIdade: ");
        int idade = scanner.nextInt();

        System.out.print("\nPeso: ");
        float peso = scanner.nextFloat();

        System.out.print("\nAltura: ");
        float altura = scanner.nextFloat();

        System.out.print("\nEstado Civíl: ");
        String estadoCivil = scanner.next();

        System.out.printf("""
                
                Seu nome é %s, portador do CPF: %s.
                Você tem %d anos, pesando %.2f Kg e medindo %.2f.
                Seu estado civíl é %s.""", nome, cpf, idade, peso, altura, estadoCivil);

        scanner.close();
    }
}