import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        System.out.println("Escreva o seu nome: ");
        String nome = leitor.nextLine();
        System.out.println("Olá, meu caro, " + nome + "! Seja bem-vindo ao nosso programa! =)");

        System.out.println("Número 1: ");
        int a = leitor.nextInt();
        System.out.println("Número 2: ");
        int b = leitor.nextInt();
        System.out.println("A soma dos dois números é: " + (a+b));
        leitor.close();
        
        Funcionario f1 = new Funcionario("Henrique", 23, "Rio Grande do Sul");
        
        Funcionario f2 = new Funcionario("Pietra", 30, "Rio Grande do Sul");

        System.out.println(f1.getNome() + " " + f2.getNome());
      
    }
}
