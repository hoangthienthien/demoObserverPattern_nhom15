package weak;

public class AppleWatchDisplay implements Observer {
    @Override
    public void update(float temp, float humidity) {
        System.out.println("Apple Watch: Đã nhận dữ liệu mới (" + temp + "°C)");
    }
}