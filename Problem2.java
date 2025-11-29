import java.util.Scanner;

public class OddSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int a = sc.nextInt();

        int num = 1; // first odd number

        for (int i = 1; i <= a; i++) {
            System.out.print(num);
            if (i < a) {
                System.out.print(", ");
            }
            num += 2; // next odd number
        }

        sc.close();
    }
}


Ex. Output

Input:
4


Output: 
1, 3, 5, 7



