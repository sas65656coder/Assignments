
package assignment_1;

public class Main {

    public static void main(String[] args) {

        // Question 1: Clone an Array
        System.out.println("Question 1:");

        Question1 q1 = new Question1();

        int[] a = {10, 20, 30, 40, 50};
        int[] b = q1.cloneArray(a);

        for (int i = 0; i < b.length; i++)
            System.out.print(b[i] + " ");

        System.out.println("\n");


        // Question 3: Remove a Specific Element
        System.out.println("Question 3:");

        Question3 q3 = new Question3();

        int[] a2 = {1, 2, 3, 4, 5};

        q3.removeElement(a2, 3);

        for (int i = 0; i < a2.length; i++)
            System.out.print(a2[i] + " ");

        System.out.println("\n");


        // Question 5: Concatenate Two Linked Lists
        System.out.println("Question 5:");

        Question5<Integer> list1 = new Question5<Integer>();
        Question5<Integer> list2 = new Question5<Integer>();

        list1.addLast(123);
        list1.addLast(345);

        list2.addLast(567);
        list2.addLast(789);

        list1.concatenate(list2);

        list1.display();

        System.out.println();


        // Question 7: Search in Singly Linked List
        System.out.println("Question 7:");

        Question7<Integer> q7 = new Question7<Integer>();

        q7.addLast(100);
        q7.addLast(200);
        q7.addLast(300);
        q7.addLast(400);

        System.out.println("Position: " + q7.search(30));

        System.out.println();


        // Question 9: Remove at Specific Position
        System.out.println("Question 9:");

        Question9<Integer> q9 = new Question9<Integer>();

        q9.addLast(111);
        q9.addLast(222);
        q9.addLast(333);
        q9.addLast(444);

        q9.remove(2);

        q9.display();

        System.out.println();


        // Question 11: Reverse Traversal of Doubly Linked List
        System.out.println("Question 11:");

        Question11<Integer> q11 = new Question11<Integer>();

        q11.addLast(11);
        q11.addLast(22);
        q11.addLast(33);
        q11.addLast(44);

        q11.reverseTraversal();

        System.out.println();


        // Question 13: Insert in Circular Linked List
        System.out.println("Question 13:");

        Question13<Integer> q13 = new Question13<Integer>();

        q13.add(0, 10);
        q13.add(1, 20);
        q13.add(2, 30);
        q13.add(1, 15);

        q13.display();

        System.out.println();


        // Question 15: Search in Circular Linked List
        System.out.println("Question 15:");

        Question15<Integer> q15 = new Question15<Integer>();

        q15.addLast(0);
        q15.addLast(01);
        q15.addLast(02);
        q15.addLast(04);

        System.out.println("Position: " + q15.search(02));

    }
}

