
import java.util.Scanner;

public class pakagemari {
    public static void main(String[] args) {

        // Instancia da class Scanner
        Scanner input = new Scanner(System.in);

        System.out.println("qual a sua primeira nota?");
        double n1 =  input.nextDouble();

        System.out.println("qual a sua segunda nota?");
        double n2 = input.nextDouble();

        System.out.println("qual a sua terceira nota?");
        double n3 = input.nextDouble();

        System.out.println("qual a sua quarta nota?");
        double n4 = input.nextDouble();

        System.out.println("qual a sua quinta nota?");
        double n5 = input.nextDouble();

        System.out.println("qual a sua sexta nota?");
        double n6 = input.nextDouble();

        System.out.println("qual a sua setima nota?");
        double n7 = input.nextDouble();

        System.out.println("qual  sua oitava nota?");
        double n8 = input.nextDouble();

        double media1Bimestre = (n1 + n2)/2;
        System.out.println(" qual o resultado do 1 bimestre: " + media1Bimestre);

        double media2Bimestre = (n3 + n4)/2;
        System.out.println(" qual o resultado do 2 bimestre:" + media2Bimestre);

        double media3Bimestre = (n5 + n6)/2;
        System.out.println(" qual o resultado do 3 bimestre:" + media3Bimestre);

        double media4Bimestre = (n7 + n8)/2;
        System.out.println(" qual o resultado do 4 bimestre:" + media4Bimestre);

        double media1Semestre = ( media1Bimestre + media2Bimestre)/2;
        System.out.println(" qual o resultado do 1semestre:" + media1Semestre);

        double media2Semestre = ( media3Bimestre + media4Bimestre)/2;
        System.out.println(" qual o resultado do 2semestre:" + media2Semestre);

        double mediaFinal = (media1Semestre + media2Semestre) /2;
        System.out.println(" qual o resultado da media final:" +mediaFinal);



    }
}