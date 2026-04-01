package pool_weather;

public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo Hồ chứa (Giả sử hệ thống nhúng của ta chỉ chịu được tối đa 50 thiết bị)
        NodePool globalPool = new NodePool(50);

        // 2. Khởi tạo Trạm thời tiết và cấp phát hồ chứa cho nó
        WeatherStation station = new WeatherStation(globalPool);

        // 3. Khởi tạo thiết bị
        PhoneDisplay iphone = new PhoneDisplay("iPhone 15 Pro");
        AppleWatchDisplay watch = new AppleWatchDisplay();

        // 4. Đăng ký
        station.registerObserver(iphone);
        station.registerObserver(watch);

        System.out.println("--- Lần 1: Có cả iPhone và Watch ---");
        station.setMeasurements(30.5f, 65.0f);

        System.out.println("\n--- Lần 2: Tháo Apple Watch ra khỏi danh sách ---");
        // Khi tháo ra, Node chứa Watch sẽ được "rửa sạch" và trả về globalPool
        station.removeObserver(watch);
        station.setMeasurements(37.5f, 60.0f);
    }
}
