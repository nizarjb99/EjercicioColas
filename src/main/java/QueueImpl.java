public class QueueImpl<E> implements Queue<E> {
    private E[] data;
    private int p;

    public QueueImpl(int len) {
        this.data = (E[]) new Object[len];
        this.p = 0;
    }

    @Override
    public void push(E e) throws FullQueueException {
        if (isFull()) throw new FullQueueException();
        this.data[this.p++] = e;
    }

    @Override
    public E pop() throws EmptyQueueException {
        if (isEmpty()) throw new EmptyQueueException();

        E element = this.data[0];


        for (int i = 1; i < this.p; i++) {
            this.data[i - 1] = this.data[i];
        }

        this.data[--this.p] = null;
        return element;
    }

    private boolean isFull() {
        return this.p == this.data.length;
    }

    private boolean isEmpty() {
        return this.p == 0;
    }

    @Override
    public int size() {
        return this.p;
    }
}
