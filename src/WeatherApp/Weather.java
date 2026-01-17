package WeatherApp;

public class Weather {
    String city;
    int temperature;
    String condition;
    int humidity;

    public Weather(String city, int temperature, String condition, int humidity) {
        this.city = city;
        this.temperature = temperature;
        this.condition = condition;
        this.humidity = humidity;
    }

    public void displayWeather() {
        System.out.println("\nWeather Report:");
        System.out.println("City: " + city);
        System.out.println("Temperature: " + temperature + "°C");
        System.out.println("Condition: " + condition);
        System.out.println("Humidity: " + humidity + "%");
    }
}