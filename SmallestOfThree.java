
    import java.util.Scanner;

public class SmallestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
      int small;
        

        if (a < b && a< c) {
            small = a;
            System.out.println("Smallest = " + small);
        }

        if (b < a && b < c) {
            small = b;
            System.out.println("Smallest = " + small);
        }
        if(c < a && c < b){
            small=c;
            System.out.println("Smallest = " + small);
        }

        
    }
}
    

