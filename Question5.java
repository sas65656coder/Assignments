
package assignment_1;

public class Question5<E> {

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

    // Question 5: Concatenate Two Linked Lists
    public void concatenate(Question5<E> list) {

        if (list.head == null)
            return;

        if (head == null) {
            head = list.head;
            tail = list.tail;
        }
        else {
            tail.setNext(list.head);
            tail = list.tail;
        }

        size = size + list.size;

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
