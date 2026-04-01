package pool_weather;

class AppleWatchDisplay implements Observer {
    @Override
    public void update(float temp, float humidity) {
        System.out.println("[Apple Watch] Thời tiết: " + temp + "°C");
    }
}
