package tp5;

import java.util.Scanner;

public class MaxMin {
    int bilangan, max, min;
    Scanner input = new Scanner(System.in);
    
    public void output(){
        for(int i = 0; i < 10; i++){
            System.out.print("" + (i+1) + " : ");
            this.bilangan = input.nextInt();
            if(i == 0){
                this.max = bilangan;
                this.min = bilangan;
            } else if(bilangan > max){
                this.max = bilangan;
            }else if(bilangan < min){
                this.min = bilangan;
            }
        }
        System.out.println("Bilangan Terbesar = " + max);
        System.out.println("Bilangan Terkecil = " + min);
    }
}
