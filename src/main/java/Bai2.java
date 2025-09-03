import java.util.*;
import java.util.Collections;
//Tim gia tri lon thu hai trong mang
public class Bai2 {
    public static void main(String[] args) {
        int max;
        int secondMax = -1;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap so phan tu trong mang ");
        int n = scanner.nextInt();
        int[] list1 = new int[n];
        //Nhap mang tu ban phim
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap phan tu thu " + (i + 1));
            int number = scanner.nextInt();
            list1[i] = number;
        }

        //Case có nhiều hơn hai phần tử
        if (list1.length >= 2) {
            max=list1[0];
            for(int i = 1; i < list1.length; i++) {
                int currentValue = list1[i];

                // Find secondMax
                if (secondMax == -1) {
                    if (currentValue < max){
                        secondMax = currentValue;
                    } else if (currentValue > max){
                        secondMax = max;
                        max = currentValue;
                    }
                } else {
                    if (currentValue > max) {
                        secondMax = max;
                        max = currentValue;
                    } else if (currentValue > secondMax) {
                        secondMax = currentValue;
                    }
                }
            }
            System.out.println("Gia tri lon thu hai trong mang la: "+ secondMax);

        } else {
            //Case có ít hơn hai phần tử
            System.out.println("Integer.MIN_VALUE");
        }
    }
}
