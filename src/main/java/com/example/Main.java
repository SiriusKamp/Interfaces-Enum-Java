package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        
        Calculavel calc = new Calculavel() {
            @Override
            public double somar(double a, double b){
              return a+b;
            }; 
            @Override
            public double dividir(double a, double b){
              return a+b;
            }; 
            @Override
            public double multiplicar(double a, double b){
              return a+b;
            }; 
            @Override
            public double subtrair(double a, double b){
              return a+b;
            }; 
          };

          System.out.println(calc.somar(10.5, 25.5));

          Pedido pedido = new Pedido("Girassol",StatusPedido.PROCESSANDO);

          System.out.println("PEDIDO : "+pedido.getNome()+"\nSTATUS : "+ pedido.getStatusAtual());
          pedido.getstatus().setProximo(pedido.getstatus(), null);
          System.out.println("PEDIDO : "+pedido.getNome()+"\nSTATUS : "+ pedido.getStatusAtual());
          pedido.getstatus().setProximo(pedido.getstatus(), null);
          System.out.println("PEDIDO : "+pedido.getNome()+"\nSTATUS : "+ pedido.getStatusAtual());
          pedido.getstatus().setProximo(pedido.getstatus(), null);
          System.out.println("PEDIDO : "+pedido.getNome()+"\nSTATUS : "+ pedido.getStatusAtual());
          pedido.getstatus().setProximo(pedido.getstatus(), StatusPedido.CANCELADO);
          System.out.println("PEDIDO : "+pedido.getNome()+"\nSTATUS : "+ pedido.getStatusAtual());

        }

    
    
}