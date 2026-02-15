
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Name ");
        String nome = scanner.nextLine();

        System.out.print("Age ");
        int idade = scanner.nextInt();

        System.out.println("Hello " + nome + ", you have " + idade + " years.");

        scanner.close();

    }
}