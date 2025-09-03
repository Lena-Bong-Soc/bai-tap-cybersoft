import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {
        //Tinh tong cac so chan
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap so nguyen duong n");
        int n = scanner.nextInt();
        int tong =0;
        for(int i=2; i<=n;i+=2){
            tong += i;
        }
        System.out.println("Tong cua cac so chan la " +tong);
    }
}
