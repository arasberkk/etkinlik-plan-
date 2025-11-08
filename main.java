import java.util.Scanner;
public class hava_sıcaklı_etkinlik {
    public static void main(String[] args) {
        int heat;
        Scanner input = new Scanner(System.in);
        System.out.println("sıcaklığı giriniz");
        heat = input.nextInt();

        if(heat < 5){
            System.out.print("kayak yapabilirsiniz");
        }else if( heat <= 25) {
            if (heat <= 15) {
                System.out.println("sinemaya gidebilirsiniz");
            }
            if (heat >= 10) {
                System.out.println("pikniğe gidebilirsiniz");
            }
            }else {
            System.out.print("yüzmeye gidebilirsiniz");
        }
    }
}
