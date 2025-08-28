
import java.util.Scanner;

public class AindaNaoSei {



        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Digite seu salário: ");
            double salario = sc.nextDouble();

            System.out.print("Percentual para gastos fixos: ");
            double fixos = sc.nextDouble();

            System.out.print("Percentual para lazer: ");
            double lazer = sc.nextDouble();

            System.out.print("Percentual para poupança: ");
            double poupanca = sc.nextDouble();

            double valorFixos = salario * (fixos / 100);
            double valorLazer = salario * (lazer / 100);
            double valorPoupanca = salario * (poupanca / 100);

            System.out.println("\n💰 fr76Resumo financeiro:");
            System.out.println("Gastos fixos: R$ " + valorFixos);
            System.out.println("Lazer: R$ " + valorLazer);
            System.out.println("Poupança: R$ " + valorPoupanca);

            sc.close();
        }
    }


