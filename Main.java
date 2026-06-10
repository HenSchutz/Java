import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        System.out.println("Escreva o seu nome: ");
        String nome = leitor.nextLine();
        System.out.println("Olá, meu caro, " + nome + "! Seja bem-vindo ao nosso programa! =)");
        leitor.close();
    }
}
