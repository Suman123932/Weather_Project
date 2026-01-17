package WeatherApp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        WeatherService service = new WeatherService();

        System.out.print("Enter city name: ");
        String city = sc.nextLine();

        Weather weather = service.getWeather(city);

        if (weather != null) {
            weather.displayWeather();
        } else {
            System.out.println("\nSorry! Weather data not available for this city.");
        }

        sc.close();
    }
}