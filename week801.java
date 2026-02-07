import java.util.Scanner;


public class week801 {
    public static void main(String []ages){
        Scanner input = new Scanner(System.in);


        int id;
        String first,last;
        int mid,fin,hw,ans;


        System.out.println("This program to compute grade");
        System.out.print("Enter id : ");
        id =input.nextInt();
        System.out.print("Enter first name: ");
        first =input.next();
        System.out.print("Enter last name: ");
        last=input.next();
        System.out.print("Enter midterm[30]: ");
        mid =input.nextInt();
        System.out.print("Enter final[30]: ");
        fin =input.nextInt();
        System.out.print("Enter homework[40]: ");
        hw =input.nextInt();
        ans = mid+fin+hw;
        char g;
        if(ans>=80){
            g='A';
        } else if (ans>=70){
            g = 'B';
        } else if (ans>=60){
            g ='C';
        } else if (ans>=50){
            g='D';
        }else {
            g ='F';
        }
        System.out.println("-------------Grade Report-----------");
        System.out.println("ID:"+id);
        System.out.println("Name:"+first);
        System.out.println("Midterm:"+mid);
        System.out.println("final:"+fin);
        System.out.println("Homework:"+hw);
        System.out.println("-------------------------------------");
        System.out.println("Total:"+ans);
        System.out.println("Grade:"+g);
        System.out.println("-------------------------------------");






    }
}



