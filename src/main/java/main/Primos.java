package main;

public class Primos extends Thread {

    public void calculaPrimo(int numero){
        if(numero < 2){
            return;
        }
        for(int i = 2; i<= numero/2;i++){
            if(numero % i == 0){
                return;
            }
        }
            System.out.println(numero +" e primo");
    }
}