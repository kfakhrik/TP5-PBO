package tp5;

import java.util.Scanner;

public class AngkaGanjil {
    int angka, jumlah;
    Scanner input = new Scanner(System.in);
    
    public void output(){
        System.out.print("Masukkan banyak angka : ");
        this.angka = input.nextInt();
        for(int i = 1; i < angka*2; i += 2){
            System.out.print(i + " ");
            this.jumlah += i;
        }
        System.out.println("Total penjumlahan : " + jumlah);
    }
}
