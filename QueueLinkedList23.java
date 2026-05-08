public class QueueLinkedList23 {
    Node23 front, rear;
    int size, maxSize;
    QueueLinkedList23(int maxSize) {
        this.front = this.rear = null;
        this.size = 0;
        this.maxSize = maxSize; }
    boolean isEmpty() {
        return size == 0; }
    boolean isFull() {
        return size == maxSize; }
    void clear() {
        front = rear = null;
        size = 0; }
    void enqueue(Mahasiswa23 mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh!");
            return; }
        Node23 baru = new Node23(mhs);
        if (isEmpty()) {
            front = rear = baru;
        } else {
            rear.next = baru;
            rear = baru; }
        size++;
        System.out.println("Mahasiswa masuk antrian: " + mhs); }
    Mahasiswa23 dequeue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
            return null; }
        Mahasiswa23 keluar = front.data;
        front = front.next;
        size--;
        if (front == null) rear = null;
        System.out.println("Mahasiswa dipanggil: " + keluar);
        return keluar; }
    void peekFront() {
        if (!isEmpty()) System.out.println("Antrian terdepan: " + front.data);
        else System.out.println("Antrian kosong!"); }
    void peekRear() {
        if (!isEmpty()) System.out.println("Antrian terakhir: " + rear.data);
        else System.out.println("Antrian kosong!"); }
    void count() {
        System.out.println("Jumlah mahasiswa dalam antrian: " + size); }
    void display() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
            return; }
        System.out.println("Isi antrian:");
        Node23 temp = front;
        while (temp != null) {
            System.out.println("- " + temp.data);
            temp = temp.next; } } }