package weak;

public class Main {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();

        PhoneDisplay iPhone = new PhoneDisplay();
        AppleWatchDisplay watch = new AppleWatchDisplay();

        weatherStation.registerObserver(iPhone);
        weatherStation.registerObserver(watch);

        System.out.println("--- Lần 1: Có cả iPhone và Watch ---");
        weatherStation.setMeasurements(30.5f, 65.0f);

        // Test 1: Xóa thủ công (như code gốc của bạn)
        System.out.println("\n--- Lần 2: Tháo Watch bằng removeObserver ---");
        weatherStation.removeObserver(watch);
        weatherStation.setMeasurements(37.5f, 60.0f);

        // Test 2: Sức mạnh của WeakReference (Tự động dọn dẹp)
        System.out.println("\n--- Lần 3: Đập nát iPhone, quên gọi removeObserver ---");

        // 1. Cắt đứt hoàn toàn sự sống của đối tượng iPhone
        iPhone = null;

        // 2. Ép máy ảo Java (JVM) chạy xe rác ngay lập tức để hốt cái iPhone bị null đi
        // (Lưu ý: System.gc() chỉ dùng để test, thực tế JVM sẽ tự canh giờ để chạy)
        System.gc();

        // Tạm dừng chương trình 100 mili-giây để chờ xe rác dọn dẹp xong
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 3. Cập nhật thời tiết!
        // Lúc này WeatherStation sẽ tự động nhận ra vỏ WeakReference của iPhone đã rỗng (== null).
        // Nó sẽ âm thầm vứt cái vỏ rỗng đó đi và không bị lỗi NullPointerException.
        weatherStation.setMeasurements(40.0f, 50.0f);
    }
}