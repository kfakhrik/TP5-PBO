package tp5;

import java.util.Scanner;

public class Floyd {
    int a;
    Scanner input = new Scanner(System.in);
    
    public void output(){
        System.out.print("Masukkan banyak baris : ");
        this.a = input.nextInt();
        
        int angka = 1;
        for(int i = 0; i < a; i++){
            for(int j = 0; j <= i; j++){
                System.out.print((angka++));
            }
            System.out.println();
        }
    }
}
