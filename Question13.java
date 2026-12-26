
package assignment_1;

public class Question13<E> {

    class Node<E> {
        private E data;
        private Node<E> next;

        public Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }

        public E getData() {
            return data;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }
    }

    private Node<E> tail = null;
    private int size = 0;

    // Question 13: Insert at Specific Position
    public void add(int position, E data) {

        if (position < 0 || position > size) {
            System.out.println("Invalid position");
            return;
        }

        if (position == 0) {
            addFirst(data);
        }
        else {
            Node<E> temp = tail.getNext();

            for (int i = 0; i < position - 1; i++)
                temp = temp.getNext();

            Node<E> newNode = new Node(data, temp.getNext());
            temp.setNext(newNode);

            if (position == size)
                tail = newNode;

            size++;
        }
    }
    public void addFirst(E data) {

        if (tail == null) {
            tail = new Node(data, null);
            tail.setNext(tail);
        }
        else {
            Node<E> newNode = new Node(data, tail.getNext());
            tail.setNext(newNode);
        }

        size++;
    }
    public void display() {

        if (tail == null)
            return;

        Node<E> temp = tail.getNext();

        do {
            System.out.print(temp.getData() + "-->");
            temp = temp.getNext();

        } while (temp != tail.getNext());

        System.out.println("go first");
    }

}
