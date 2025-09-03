import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args) {
        //Dem so tu trong chuoi
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao mot chuoi");
        String chuoi = scanner.nextLine();
        String[] words = chuoi.trim().split("\\s+");
        System.out.println("So tu trong mang bang: "+ words.length);

    }
}
