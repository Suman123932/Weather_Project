package WeatherApp;

public class WeatherService {

    public Weather getWeather(String city) {

        if (city.equalsIgnoreCase("Delhi")) {
            return new Weather("Delhi", 35, "Sunny", 40);
        } 
        else if (city.equalsIgnoreCase("Mumbai")) {
            return new Weather("Mumbai", 30, "Humid", 70);
        } 
        else if (city.equalsIgnoreCase("Kolkata")) {
            return new Weather("Kolkata", 32, "Cloudy", 65);
        } 
        else if (city.equalsIgnoreCase("Chennai")) {
            return new Weather("Chennai", 34, "Hot", 60);
        } 
        else {
            return null;
        }
    }
}