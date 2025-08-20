import java.util.Scanner;

public class Percabangan {
    public static void main(String[] args) {
          Scanner input = new Scanner(System.in);
          System.out.println("masukkan warna lampu=");
          String warnalampu=input.next();

          switch (warnalampu) {
            case "hijau":
                System.out.println("boleh jalan");
                break;


    case "kuning":
        System.out.println("hati hati");
        break;

case "merah":
System.out.println("berhenti");
break;


    default:
    System.out.println("warna tidak di kenali");
        break;
}



          
         
          }
    }
    

