import java.util.Scanner;

public class Bai1BaSao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi ban nhap so luong phan tu: ");
        int number = scanner.nextInt();
        System.out.println("Moi ban nhap target: ");
        int target = scanner.nextInt();
        System.out.println("Moi ban nhap tung phan tu ");
        int[] listNumbers = new int[number];
        for(int i=0; i<number; i++){
            System.out.println("Phan tu thu "+ (i+1));
            int item = scanner.nextInt();
            listNumbers[i]=item;
        }
        int left =0;
        int right = listNumbers.length-1;
        while(left<right){
            int sum = listNumbers[left] + listNumbers[right];
            if(sum==target){
                System.out.println("Tim thay tai vi tri: [" + (left+1) + ", " + (right+1) + "]");
                System.out.println();
                break; //Tim thay roi thi thoat vong lap
            }
            else if(sum>target){
                right = right-1;
            }
            else{
                left = left+1;
            }
        }
        if(left==right){
            System.out.println("Khong co cac so phu hop ");
        }
    }
    }

