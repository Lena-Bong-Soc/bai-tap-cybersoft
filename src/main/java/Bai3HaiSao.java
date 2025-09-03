import java.util.Scanner;

public class Bai3HaiSao {
    public static void main(String[] args) {
        //Xoa ky tu lap lai trong chuoi
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao mot chuoi: ");
        String str = scanner.nextLine();
        String newStr = "";
        for(int i=0; i<str.length();i++){
            char c = str.charAt(i);

            //Neu ky tu dang xet co trong newString thi bo qua
            if(newStr.indexOf(c) !=-1){
                continue;
            }

                newStr = newStr + c;
        }
        System.out.println("Chuoi moi: "+newStr);
    }
}
