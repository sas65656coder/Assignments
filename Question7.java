
package assignment_1;

public class Question7<E> {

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

    // Question 7: Search for an element in Singly Linked List
    public int search(E value) {

        Node<E> temp = head;
        int position = 0;

        while (temp != null) {

            if (temp.getData().equals(value))
                return position;

            temp = temp.getNext();
            position++;
        }

        return -1;
    }

}
