package pool_weather;

public class WeatherStation {
    private ObserverNode head; // Điểm bắt đầu của danh sách liên kết
    private NodePool pool;     // Hồ chứa Node dùng chung

    private float temp;
    private float humidity;

    public WeatherStation(NodePool pool) {
        this.pool = pool;
    }

    public void registerObserver(Observer o) {
        // Mượn 1 Node từ hồ chứa và gắn thiết bị vào
        ObserverNode newNode = pool.acquire(o);

        // Chèn Node này vào đầu danh sách (Thời gian O(1))
        if (head != null) {
            head.prev = newNode;
        }
        newNode.next = head;
        head = newNode;
    }

    public void removeObserver(Observer o) {
        ObserverNode current = head;
        while (current != null) {
            if (current.target == o) {
                // Tháo tác nối lại mắt xích
                if (current.prev != null) current.prev.next = current.next;
                else head = current.next; // Nếu nó đang đứng đầu

                if (current.next != null) current.next.prev = current.prev;

                // THAO TÁC QUAN TRỌNG: Trả vỏ Node lại cho hồ chứa
                pool.release(current);
                return;
            }
            current = current.next; // Nhảy sang Node tiếp theo
        }
    }

    public void notifyObservers() {
        ObserverNode current = head;
        // Duyệt danh sách liên kết và đẩy (push) dữ liệu
        while (current != null) {
            current.target.update(temp, humidity);
            current = current.next;
        }
    }

    public void setMeasurements(float temp, float humidity) {
        this.temp = temp;
        this.humidity = humidity;
        notifyObservers();
    }
}