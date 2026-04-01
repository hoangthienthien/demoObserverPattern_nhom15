package pool_weather;

public class NodePool {
    private ObserverNode freeHead;

    public NodePool(int poolSize) {
        for (int i = 0; i < poolSize; i++) {
            ObserverNode node = new ObserverNode();
            node.next = freeHead;
            freeHead = node;
        }
    }

    public ObserverNode acquire(Observer target) {
        if (freeHead == null) {
            throw new RuntimeException("Lỗi: Đã hết bộ nhớ cấp phát cho Observer!");
        }
        ObserverNode node = freeHead;
        freeHead = freeHead.next; // Rút Node trên cùng ra

        node.reset();
        node.target = target;
        return node;
    }

    public void release(ObserverNode node) {
        node.reset();
        node.next = freeHead;
        freeHead = node;
    }
}