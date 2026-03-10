
import java.util.Scanner;

public class point{

    public static  void main(String[] args){
        Scanner inceleyici = new Scanner(System.in);
        String mesagge1;
        String mesagge2;
        System.out.println("mesaj1 bekleniyor:");
        mesagge1= inceleyici.nextLine().trim();
        System.out.println("mesaj2 bekleniyor:");
        mesagge2= inceleyici.nextLine().trim();
        System.out.println("message1 uzunlugu:"+mesagge1.length()+"\nmessage2 uzunlugu:"+mesagge2.length());
        if (mesagge1.equals(mesagge2)){
            System.out.println("mesaj1 ile mesaj 2 tıpatıp aynı");
        }
        else if(mesagge1.equalsIgnoreCase(mesagge2)){
            System.err.println("mesaj1 ile mesaj2 nin karakterleri aynı");
        }
        else if(mesagge1.compareTo(mesagge2)<=0){
            System.out.println("mesaj1 mesaj2ye kıyasla alfabede geride geliyor");
        }
        else System.out.println("mesaj2 mesaj1 e kıyasla alfabade ileride ");
    }
}