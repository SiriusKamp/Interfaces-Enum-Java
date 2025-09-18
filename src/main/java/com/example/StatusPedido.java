package com.example;
public enum StatusPedido {
 PENDENTE("Pendente aprovação"),
 PROCESSANDO("Pedido em processamento"),
 ENVIADO("Pedido enviado"),
 ENTREGUE("Pedido entregue"),
 CANCELADO("Pedido cancelado");

 private final String descricao;
 private StatusPedido proximo;

 private StatusPedido(String descricao) {
     this.descricao = descricao;
 }

 public String getDescricao() {
     return descricao;
 }

 public StatusPedido getProximo() {
     return proximo;
 }

 // 🔹 Bloco estático para definir os encadeamentos
 static {
     PENDENTE.proximo = PROCESSANDO;
     PROCESSANDO.proximo = ENVIADO;
     ENVIADO.proximo = ENTREGUE;
     ENTREGUE.proximo = ENTREGUE;
     CANCELADO.proximo = CANCELADO;
 }

}
