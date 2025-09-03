import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        //Xoa Nguyen Am trong chuoi
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao mot chuoi");
        String input = scanner.nextLine();
        String result ="";
        for(int i=0; i<input.length();i++){
            char c = input.charAt(i);
            if(c!='a' && c!='e' && c!='i' && c!='o' && c!='u' ){
                result += c;
            }
        }
        System.out.println("In ra ket qua " + result);
    }
}
