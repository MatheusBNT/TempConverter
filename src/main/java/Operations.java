import java.util.Scanner;

public class Operations {

    Scanner input = new Scanner(System.in);
    double celsius;
    double fahrenheit;
    double kelvins;

    public void CelsiusToConver(int conversor) {
        switch (conversor) {
            case 1:
                System.out.print("Digíte o valor da operação: ");
                celsius = input.nextDouble();
                System.out.println(celsius + "°C");
            case 2:
                celToFahren();
            case 3:
                celToKelvin();
        }
    }

    public void fahrenToConver(int conversor) {
        switch (conversor) {
            case 1:
                fahrenToCelsius();
            case 2:
                System.out.print("Digíte o valor da operação: ");
                fahrenheit = input.nextDouble();
                System.out.println(fahrenheit + "°F");
            case 3:
                fahrenToKelvin();
        }
    }

    public void kelvinToConver(int conversor) {
        switch (conversor) {
            case 1:
                kelvinToCelsius();
            case 2:
                kelvinToFahren();
            case 3:
                System.out.print("Digíte o valor da operação: ");
                kelvins = input.nextDouble();
                System.out.println(kelvins + "°K");
        }
    }

    //operações de celsius
    private void celToFahren() {
        System.out.print("Digíte o valor da operação: ");
        celsius = input.nextDouble();
        fahrenheit = (celsius * 9 / 5) + 32;
        System.out.println(celsius + "°C em fahrenheit é/são: " + fahrenheit + "°F");
    }

    private void celToKelvin() {
        System.out.print("Digíte o valor da operação: ");
        celsius = input.nextDouble();
        kelvins = celsius + 273.15;
        System.out.println(celsius + "°C em Kelvins é/são: " + kelvins + "°K");
    }

    //operações de fahrenheits
    private void fahrenToKelvin() {
        System.out.print("Digite o valor da operação: ");
        fahrenheit = input.nextDouble();
        kelvins = (fahrenheit - 32) * 5 / 9 + 237.15;
        System.out.println(fahrenheit + "°F em Kelvins é/são: " + kelvins + "°K");
    }

    private void fahrenToCelsius() {
        System.out.print("Digite o valor da operação: ");
        fahrenheit = input.nextDouble();
        celsius = (fahrenheit - 32) * 5 / 9;
        System.out.println(fahrenheit + "°F em Celsius é/são: " + celsius + "°C");
    }

    //operações de kelvins
    private void kelvinToCelsius(){
        System.out.print("Digite o valor da operação: ");
        kelvins = input.nextDouble();
        celsius = (kelvins - 273.15);
        System.out.println(kelvins + "°F em Celsius é/são: " + celsius + "°C");
    }

    private void kelvinToFahren(){
        System.out.print("Digite o valor da operação: ");
        kelvins = input.nextDouble();
        fahrenheit = (kelvins - 273.15) * 9 / 5 + 32;
        System.out.println(kelvins + "°F em Fahrenheits é/são: " + fahrenheit + "°C");
    }
}
