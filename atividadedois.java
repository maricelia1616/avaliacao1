import java.util.Scanner;

public class atividadedois {
    public static void main(String[] args) {

        Scanner Scanner = new Scanner(System.in);

        //solicita a temperatura em Celsius
        System.out.print(" Digite a temperatura em celsius (c): ");
        double celsius = Scanner.nextDouble();

        //Converta para Fahrenheit e Kelvin
        double fahrenheit = (celsius * 9/5) + 32;;
        double kelvin = celsius + 273.15;

        //Exibe os resultados
        System.out.println(" Temperatura em celsius" + celsius + "°C");
        System.out.println(" Temperatura em fahrenheit:" + fahrenheit + "°F");
        System.out.println(" Temperatura em Kelvin:" + kelvin + "°K");

    }
}
