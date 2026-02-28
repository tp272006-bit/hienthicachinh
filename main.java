import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        int choice = -1;
        Scanner sc = new Scanner(System.in);
        System.out.println("chon hinh: ");
        System.out.println("1. hinh chu nhat");
        System.out.println("2. tam giac vuong duoi");
        System.out.println("3. tam giac vuong tren");
        System.out.println("4. tam giac can");
        choice = sc.nextInt();
        switch (choice) {
            case 1:
                for (int a = 0; a < 3; a++) {
                   for (int b = 0; b < 5; b++) {
                       System.out.print("*");
                   }
                    System.out.println("");
                }
            case 2:
                for (int i = 1; i <= 5; i++) {
                    for (int j = 1; j < i; j++) {
                        System.out.print("*");
                    }
                    System.out.println("");
                }
            case 3:
                for (int i = 6; i >= 1; i--){
                    for (int j = 1; j <= i; j++) {
                        System.out.print("*");
                    }
                    System.out.println("");
                }
            case 4:
                for (int i = 1; i <= 5; i++){
                    for (int j = 1; j < 5 - i; j++){
                        System.out.print(" ");
                    }
                    for (int k = 1; k <= 2*i - 1; k++){
                        System.out.print("*");
                    }
                    System.out.println();
                }
        }
    }
}
