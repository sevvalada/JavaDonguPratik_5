import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen Üssü Alınacak Sayıyı Giriniz");
        int n= input.nextInt();
        System.out.print("Lütfen Sayının Üssünü Giriniz");
        int r= input.nextInt();
        int total=1;
        for(int i=1;i<=r;i++){
            total=total*n;
        }
        System.out.println(n+"^"+r+"="+total);
    }
}