package pool_weather;

class PhoneDisplay implements Observer {
    private String name;
    public PhoneDisplay(String name) { this.name = name; }

    @Override
    public void update(float temp, float humidity) {
        System.out.println("[" + name + "] Cập nhật: " + temp + "°C, Độ ẩm: " + humidity + "%");
    }
}


