// Program: find the sum and average of the numbers in an array
public class ArraySumAverage {
    public static void main(String[] args) {
        int[] marks = {78, 85, 62, 90, 74};

        int sum = 0;
        for (int m : marks) {
            sum = sum + m;
        }
        double average = (double) sum / marks.length;

        System.out.println("Marks count: " + marks.length);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
    }
}
