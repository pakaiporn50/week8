import java.util.Scanner;

public class week803 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] id = new int[10];
        String[] first = new String[10];
        String[] last = new String[10];
        int[] mid = new int[10];
        int[] fin = new int[10];
        int[] hw = new int[10];
        int[] total = new int[10];
        char[] grade = new char[10];

        System.out.println("This program to compute grade");


        for (int i = 0; i < 10; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter id : ");
            id[i] = input.nextInt();

            System.out.print("Enter first name : ");
            first[i] = input.next();

            System.out.print("Enter last name : ");
            last[i] = input.next();

            System.out.print("Enter midterm [30] : ");
            mid[i] = input.nextInt();

            System.out.print("Enter final [30] : ");
            fin[i] = input.nextInt();

            System.out.print("Enter homework [40] : ");
            hw[i] = input.nextInt();

            total[i] = mid[i] + fin[i] + hw[i];

            if (total[i] >= 80)
                grade[i] = 'A';
            else if (total[i] >= 70)
                grade[i] = 'B';
            else if (total[i] >= 60)
                grade[i] = 'C';
            else if (total[i] >= 50)
                grade[i] = 'D';
            else
                grade[i] = 'F';
        }



        for (int i = 0; i < 10; i++) {
            System.out.println("------------- Student " + (i + 1) + " -----------");
            System.out.println("ID : " + id[i]);
            System.out.println("Name : " + first[i] + " " + last[i]);
            System.out.println("Midterm : " + mid[i]);
            System.out.println("Final : " + fin[i]);
            System.out.println("Homework : " + hw[i]);
            System.out.println("Total : " + total[i]);
            System.out.println("Grade : " + grade[i]);
        }
    }
}
