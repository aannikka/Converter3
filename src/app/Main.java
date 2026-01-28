package app;

public class Main {

    public static void main(String[] args) {
        double fahrenheit = 32;
        double resultCelsius = convertFToC(fahrenheit);
        System.out.println("This is a converter app.");
        System.out.println("Result is: " + resultCelsius + " °C");
    }

    private static double convertFToC (double fahrenheit) {
        return (fahrenheit -32) / 1.8;
    }
}
