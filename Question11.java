
package assignment_1;

public class Question11<E> {

    class Node<E> {
        private E data;
        private Node<E> next;
        private Node<E> prev;

        public Node(E data, Node<E> next, Node<E> prev) {
            this.data = data;
            this.next = next;
            this.prev = prev;
        }

        public E getData() {
            return data;
        }

        public Node<E> getPrev() {
            return prev;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }
    }

    private Node<E> head = null;
    private Node<E> tail = null;

    public void addLast(E data) {

        Node<E> newNode = new Node(data, null, tail);

        if (head == null)
            head = newNode;
        else
            tail.setNext(newNode);

        tail = newNode;
    }

    // Question 11: Reverse Traversal
    public void reverseTraversal() {

        Node<E> temp = tail;

        while (temp != null) {
            System.out.print(temp.getData() + "-->");
            temp = temp.getPrev();
        }

        System.out.println("null");
    }
}
