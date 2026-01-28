package app;

public class Main {

    public static void main(String[] args) {
        double fahrenheit = 32;
        double celsius = 120;
        double resultCelsius = convertFToC(fahrenheit);
        double resultFahrenheit = convertCToF(celsius);
        System.out.println("This is a converter app.");
        System.out.println("Result is: " + resultCelsius + " °C and " + resultFahrenheit + " °F.");
    }

    private static double convertFToC (double fahrenheit) {
        return (fahrenheit -32) / 1.8;
    }

    private static double convertCToF (double celsius) {
        return (celsius * 1.8) + 32;
    }
}
