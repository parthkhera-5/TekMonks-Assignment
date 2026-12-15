import java.util.*;
public class ATMTeller {
    public static void atmDis(int[] li, int n) {
        for (int i = 0; i < n; i++) {
            int item = li[i];
            if (item > 0 && item % 100 == 0 && item <= 20000) {
                
                int amount = item;

                int fiveNote = 0;
                int twoNote = 0;
                int oneNote = 0;

                while (item >= 500) {
                    fiveNote++;
                    item = item - 500;
                }

                while (item >= 200) {
                    twoNote++;
                    item = item - 200;
                }

                while (item >= 100) {
                    oneNote++;
                    item = item - 100;
                }

                System.out.println("Notes of amount " + amount + " are:");
                System.out.println("500: " + fiveNote +
                                   ", 200: " + twoNote +
                                   ", 100: " + oneNote);
            } 
            else {
                System.out.println("INVALID AMOUNT");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of amounts:");
        int numAmount = sc.nextInt();
        int[] list1 = new int [numAmount];
        System.out.println("Enter the amount values:");
        for(int i=0; i<numAmount; i++){
            list1[i] = sc.nextInt();
        }
        atmDis(list1, numAmount);
    }
}
