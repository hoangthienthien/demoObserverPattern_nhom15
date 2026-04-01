package pull;

public class Main {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();

        // Truyền weatherStation vào để Observer biết chỗ mà Pull dữ liệu
        PhoneDisplay iPhone = new PhoneDisplay(weatherStation);
        AppleWatchDisplay watch = new AppleWatchDisplay(weatherStation);

        weatherStation.registerObserver(iPhone);
        weatherStation.registerObserver(watch);

        System.out.println("--- Cập nhật trạng thái trạm ---");
        weatherStation.setMeasurements(32.0f, 60.0f);
    }
}
