package main;

import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

public class Principal {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("digite  o numero inicial: ");
        int inicio = sc.nextInt();
        
        System.out.print("digite  o numero final: ");
        long fim = sc.nextInt();
        
        Primos calculo = new Primos();
        
        
        
        AtomicInteger contador = new AtomicInteger(inicio);
        
       Runnable tarefa = () -> {
           int numero;
           while((numero = contador.getAndIncrement()) <= fim){
           calculo.calculaPrimo(numero);
           }
       }; 
       new Thread(tarefa, "T1").start();
       new Thread(tarefa, "T2").start();
       new Thread(tarefa, "T3").start();
       new Thread(tarefa, "T4").start();
       new Thread(tarefa, "T5").start();
       new Thread(tarefa, "T6").start();
       new Thread(tarefa, "T7").start();
       new Thread(tarefa, "T8").start();
       new Thread(tarefa, "T9").start();
       new Thread(tarefa, "T10").start();
       new Thread(tarefa, "T11").start();
       new Thread(tarefa, "T12").start();
       new Thread(tarefa, "T13").start();
       new Thread(tarefa, "T14").start();
       new Thread(tarefa, "T15").start();
       new Thread(tarefa, "T16").start();
    }
}
