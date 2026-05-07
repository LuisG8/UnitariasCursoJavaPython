package org.example;

public class Calculator {

    public int sum(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int mul(int a, int b){
        return a*b;
    }

    public int div(int a, int b){
        return a/b;
    }

    public int divByZero(int a, int b){
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }

        return a / b;

    }

    public void longTaskOperation(){
        try{
            Thread.sleep(1000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}