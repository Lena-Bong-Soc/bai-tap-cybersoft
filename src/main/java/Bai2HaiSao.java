import java.util.Scanner;

public class Bai2HaiSao {
    public static void main(String[] args) {
        //Kiem tra doi xung
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao chuoi can kiem tra: ");
        String str = scanner.nextLine();
        boolean isDoiXung = true;
        for (int i = 0; i < Math.floor(str.length() / 2); i++) {

        }
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                isDoiXung = false;
                break; //Thoat vong lap
            }
            left = left + 1;
            right = right - 1;

        }
        if (isDoiXung) {
            System.out.println("Chuoi doi xung");
        } else {
            System.out.println("KHONG doi xung");
        }
    }
}
