import java.util.Scanner;

public class NumberArray {
    public static void main(String[] args) {
        int size;
        int[] array;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("Size array : ");
            size = sc.nextInt();
            if (size > 20) {
                System.out.println("Size must be less than 20");
            }
        } while (size > 20);

        array = new int[size];
        int i = 0;
        while (i < array.length) {
            System.out.println("Enter element " + (i + 1) + " : ");
            array[i] = sc.nextInt();
            i++;
        }

        System.out.println("In ra gia tri: ");
        for (int j = 0; j < array.length; j++) {
            System.out.println(array[j]);
        }

        int max = array[0];
        int index = 1;
        for (int k = 0; k < array.length; k++) {
            if (array[k] > max) {
                max = array[k];
                index = k + 1;
            }
        }

        System.out.println("Max = " + max);
    }
}