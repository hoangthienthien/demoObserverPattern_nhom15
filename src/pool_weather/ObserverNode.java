package pool_weather;

public class ObserverNode {
    public ObserverNode prev;
    public ObserverNode next;
    public Observer target; // Trỏ về thiết bị thật (Phone, Watch...)

    public void reset() {
        this.prev = null;
        this.next = null;
        this.target = null;
    }
}