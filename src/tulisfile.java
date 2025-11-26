import java.io.*;
import java.util.*;
public class tulisfile {
    public static void main (String [] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input digit terakhir NPM anda : ");
        int digit = scanner.nextInt();
        System.out.println("NPM genap mengisi 6 data " );
        System.out.println("NPM ganjil mengisi 5 data " );
        scanner.nextLine();

        int jumlahdata;
        if (digit % 2 == 0) {
            jumlahdata=6;

        } else {
            jumlahdata=5;
        }
        try{
            FileOutputStream out = new FileOutputStream("C:/BERKASGALUH/data.txt");
            PrintStream p = new PrintStream(out);

            for (int i=0; i<jumlahdata; i++){
                System.out.println("\nData ke - "+(i+1));
                System.out.print("Input NIS : ");
                String nis = scanner.nextLine();
                System.out.print("Input Nama : ");
                String nama = scanner.nextLine();
                System.out.print("Input nilai : ");
                int nilai = scanner.nextInt();
                scanner.nextLine();
                //System.out.println();

                p.println(nis+"_"+nilai+"_"+nama);
            } System.err.println("\nData berhasil disimpan");
            p.close();
            out.close();
        } catch (IOException e ) {
            System.out.println("kesalahan : " + e.getMessage());
        }
        scanner.close();
    }
}
