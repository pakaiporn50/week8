import java.util.Scanner;


public class student80103 {
    int id;
    String first,last;
    int mid,fin,hw,ans;
    char g;




    public void readData(){
        Scanner input = new Scanner(System.in);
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
    }
    public  void findTotal(){
        ans = mid+fin+hw;
    }
    public void computeGrade(){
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
    }
    public void showReport(){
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
