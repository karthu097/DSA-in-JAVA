import java.util.*;

class Maths {
    public int countDigit(int num){
        int count =0;
        if(num == 0){
            return 1;
        }
        num=Math.abs(num);
        while(num >0){
            count++;
            num = num /10;
        }
    return count;
    }
    public int reverseNum(int num){
        int  reverse =0;
        while(num>0){
            int digit = num % 10;
            reverse = reverse * 10 + digit ;
            num = num/10;
        }
        return reverse;
    }
    public boolean CheckPoint(int n){
        int orig =n;
        int reverse =0;
        while(n>0){
            int digit =n%10;
            reverse = reverse * 10 + digit;
            n=n/10;
        }
        if(orig==reverse){
            return true;
        }else{
            return false;
        }

    }
    public int findGCD(int a,int b){
        while(a%b !=0 ){
            int remin = a % b;
            a=b;
            b=remin;
        }
        return b ;
    }
    public boolean Amstrong(int n){
        int orginal = n;
        int digits = countDigit(n);
        int sum = 0;
        while(n>0){
            int digit = n%10;
            int power =1;
            for(int i =1 ;i<=digits ;i++){
                power = power * digit;
            }
            sum = sum + power ;
            n = n/10;
        }
        if(sum==orginal){
            return true;
        }else {
            return false;
        }

    }
    public void printDivisors(int n){
        for(int i =1;i<=n;i++){
        if(n%i==0){
            System.out.print(i + " ");
        }
        }
        System.out.println();

    }
    public boolean checkprime(int n){
        int count =0;
        for(int i =1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==2){
            return true;
        }else{
            return false;
        }
    }
}
public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Maths ma = new Maths();
        int choice;
        do {
            System.out.println("===Maths===");

            System.out.println("1. counting Digits");
            System.out.println("2. Reverse Number");
            System.out.println("3. Check Palindrome");
            System.out.println("4. Find GCD/HCF");
            System.out.println("5. Armstrong Number");
            System.out.println("6. Print All Divisors");
            System.out.println("7. Check Prime");
            System.out.println("0. Exit");

            System.out.println("Enter your choice : ");
            choice = sc.nextInt();
            switch (choice) {

                case 1:

                    System.out.print("Enter number: ");

                    int n1 = sc.nextInt();

                    System.out.println("Number of digits: " +
                            ma.countDigit(n1));

                    break;

                case 2:

                    System.out.print("Enter number: ");

                    int n2 = sc.nextInt();

                    System.out.println("Reverse number: " +
                            ma.reverseNum(n2));

                    break;

                case 3:

                    System.out.print("Enter number: ");

                    int n3 = sc.nextInt();

                    if (ma.CheckPoint(n3)) {

                        System.out.println("Palindrome Number");

                    } else {

                        System.out.println("Not a Palindrome Number");
                    }

                    break;

                case 4:

                    System.out.print("Enter two numbers: ");

                    int a = sc.nextInt();

                    int b = sc.nextInt();

                    if (a > 0 && b > 0) {
                        System.out.println("GCD: " +
                                ma.findGCD(a, b));
                    } else {
                        System.out.println("Enter positive numbers");
                    }

                    break;

                case 5:

                    System.out.print("Enter number: ");

                    int n5 = sc.nextInt();

                    if (ma.Amstrong(n5)) {

                        System.out.println("Armstrong Number");

                    } else {

                        System.out.println("Not an Armstrong Number");
                    }

                    break;

                case 6:

                    System.out.print("Enter number: ");

                    int n6 = sc.nextInt();

                    System.out.print("Divisors: ");

                    ma.printDivisors(n6);

                    break;

                case 7:

                    System.out.print("Enter number: ");

                    int n7 = sc.nextInt();

                    if (ma.checkprime(n7)) {

                        System.out.println("Prime Number");

                    } else {

                        System.out.println("Not a Prime Number");
                    }

                    break;

                case 0:

                    System.out.println("Program Ended");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 0);


    }
}
