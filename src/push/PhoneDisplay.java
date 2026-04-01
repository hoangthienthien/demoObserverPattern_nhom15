package push;

public class PhoneDisplay implements Observer {
    @Override
    public void update(float temp, float humidity) {
        System.out.println("iPhone: Cập nhật nhiệt độ " + temp + "°C và độ ẩm " + humidity + "%");
    }
}
