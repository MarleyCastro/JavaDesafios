/******************************************************************************

 Online Java Compiler.
 Code, Compile, Run and Debug java program online.
 Write your code in this editor and press "Run" button to execute it.

 *******************************************************************************/
import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("---------------------");
        System.out.println("--- CONSULTORIA  ---------");
        System.out.println("---------------------");

        double Mounth = 0;
        double Amount = 0;

        System.out.println("Qual foi o mês:");
        Mounth = sc.nextDouble();

        int attempts = 0;
        while (Mounth > 12){
            System.out.println("Digite um mês válido!!");
            Mounth = sc.nextDouble();

            if (attempts > 4){
                System.out.println("ATENÇÃO VOCÊ EXEDEU O Nª DE TENTATIVAS");
                System.exit(0);
            }
            System.out.println("ATENÇÃO VOCÊ TEM " + attempts + " TENTATIVAS !!");
            attempts++;
        }

        System.out.println("Qual a quantidade de produtos foi vendido esse mês:");
        Amount = sc.nextDouble();

        double Total = Amount * Mounth;

        System.out.println("Resoutado " + Total);
    }
}