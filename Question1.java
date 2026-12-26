package assignment_1;

public class Question1 {


        // Question 1: Clone an Array
        public int[] cloneArray(int[] a) {

            int[] b = new int[a.length];

            for (int i = 0; i < a.length; i++) {
                b[i] = a[i];
            }

            return b;
        }
    }


