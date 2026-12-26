package assignment_1;

public class Question3 {


        // Question 3: Remove a Specific Element from an Array

        public void removeElement(int[] a, int value) {

            int index = -1;

            for (int i = 0; i < a.length; i++) {
                if (a[i] == value) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("Element not found");
            }
            else {
                for (int i = index; i < a.length - 1; i++) {
                    a[i] = a[i + 1];
                }

                a[a.length - 1] = Integer.MIN_VALUE;
            }
        }
}
