package tp5;

import java.util.Scanner;

public class Penjumlahan {
    int a;
    float bilangan;
    Scanner input = new Scanner(System.in);
    
    public void output(){
        System.out.print("Jumlah bilangan : ");
        this.a = input.nextInt();
        for(int i = 0; i < a; i++){
            System.out.print("Bilangan ke-" + (i+1) + " : ");
            this.bilangan += input.nextDouble();
        }
        System.out.println("Total jumlah bilangan = " + bilangan);
        System.out.println("Rata-rata bilangan = " + bilangan);
    }
}
