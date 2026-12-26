
package assignment_1;

public class Question9<E> {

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

    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    public void addLast(E data) {
        Node<E> newNode = new Node(data, null);

        if (head == null)
            head = newNode;
        else
            tail.setNext(newNode);

        tail = newNode;
        size++;
    }

    // Question 9: Remove at Specific Position from Singly Linked List
    public E remove(int position) {

        if (position < 0 || position >= size)
            return null;

        if (position == 0) {
            E delete = head.getData();
            head = head.getNext();
            size--;

            if (size == 0)
                tail = null;

            return delete;
        }

        Node<E> temp = head;

        for (int i = 0; i < position - 1; i++) {
            temp = temp.getNext();
        }

        E delete = temp.getNext().getData();

        temp.setNext(temp.getNext().getNext());

        if (position == size - 1)
            tail = temp;

        size--;

        return delete;
    }

    public void display() {
        Node<E> temp = head;

        while (temp != null) {
            System.out.print(temp.getData() + "-->");
            temp = temp.getNext();
        }

        System.out.println("null");
    }
}
