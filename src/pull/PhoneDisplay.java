package pull;

public class PhoneDisplay implements Observer {
    private WeatherStation weatherStation; // Giữ kết nối tới trạm

    public PhoneDisplay(WeatherStation ws) {
        this.weatherStation = ws;
    }

    @Override
    public void update() {
        // Chủ động "kéo" (Pull) dữ liệu mình cần
        float temp = weatherStation.getTemp();
        System.out.println("iPhone (Pull): Cập nhật nhiệt độ mới là " + temp);
    }
}