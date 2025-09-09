import java.util.Scanner;

public class UserChoice {
    Scanner input = new Scanner(System.in);
    Operations operation = new Operations();

    public void escolhaDeOperacao() {
        System.out.println("Escolha a temperatura que deseja converter:");
        System.out.println("[1] Celsius");
        System.out.println("[2] Fahrenheit");
        System.out.println("[3] Kelvin");
        int escolha = input.nextInt();
        System.out.println("Converter para: ");
        System.out.println("[1] Celsius");
        System.out.println("[2] Fahrenheit");
        System.out.println("[3] Kelvin");
        int conversor = input.nextInt();
        switch (escolha) {
            case 1:
                operation.CelsiusToConver(conversor);
                break;
            case 2:
                operation.fahrenToConver(conversor);
                break;
            case 3:
                operation.kelvinToConver(conversor);
                break;
        }
    }
}
