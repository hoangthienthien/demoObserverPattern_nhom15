package pull;

public class AppleWatchDisplay implements Observer {
    private WeatherStation weatherStation;

    public AppleWatchDisplay(WeatherStation ws) {
        this.weatherStation = ws;
    }

    @Override
    public void update() {
        // Chỉ lấy độ ẩm, không lấy nhiệt độ (Tùy biến cao)
        float humidity = weatherStation.getHumidity();
        System.out.println("Apple Watch (Pull): Độ ẩm hiện tại là " + humidity + "%");
    }
}
