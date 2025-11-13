package tp5;

public class Increment {
    int i;
    
    public void output(){
        this.i = 1;
        System.out.println("Angka awal = " + i);
        while(i<=5){
            System.out.println("Angka i++ " + i + " = " + (i++));
        }
        System.out.println();
        i = 1;
        while(i<=5){
            System.out.println("Angka ++i " + i + " = " + (++i));
        }
    }
}
