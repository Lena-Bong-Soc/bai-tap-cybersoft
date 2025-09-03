import java.util.Scanner;

public class Bai5 {
    public static void main(String[] args) {
        //In chu cai dau cua moi tu
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao mot chuoi:");
        String chuoi = scanner.nextLine();
        //Tach chuoi
        String[] words = chuoi.trim().split("\\s+");

        // Xây dựng chuỗi kết quả
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(word.charAt(0)).append(" ");
        }

        // In ra kết quả, trim() để bỏ dấu cách cuối
        System.out.println("Cac chu cai dau la: " + result.toString().toUpperCase().trim());

    }
}
