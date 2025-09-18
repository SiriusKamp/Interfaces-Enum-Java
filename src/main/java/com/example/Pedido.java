package com.example;

public class Pedido {
 private String nome;
 private StatusPedido status;

 public Pedido(String nome, StatusPedido status){
this.nome = nome;
this.status = status;
 }

 public String getStatusAtual(){
  return status.name()+" "+ status.getDescricao();
 }
 public String getNome(){
  return this.nome;
 }
 public StatusPedido getstatus(){
  return this.status;
 }

 public void setProximo(StatusPedido statusPersonalizado) {
  if(statusPersonalizado == null)
  this.status = status.getProximo();
 
else
this.status = statusPersonalizado;
 }
 
}