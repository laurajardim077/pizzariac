package com.itb.inf2cm.pizzariac.model.entity;

         public class itemPedido {

        private Long idItemPedido;
        private int quantidadeItem;
        private boolean codStatus;
        private double valorUnitario;

             public Long getIdItemPedido() {
                 return idItemPedido;
             }

             public void setIdItemPedido(Long idItemPedido) {
                 this.idItemPedido = idItemPedido;
             }

             public int getQuantidadeItem() {
                 return quantidadeItem;
             }

             public void setQuantidadeItem(int quantidadeItem) {
                 this.quantidadeItem = quantidadeItem;
             }

             public boolean isCodStatus() {
                 return codStatus;
             }

             public void setCodStatus(boolean codStatus) {
                 this.codStatus = codStatus;
             }

             public double getValorUnitario() {
                 return valorUnitario;
             }

             public void setValorUnitario(double valorUnitario) {
                 this.valorUnitario = valorUnitario;
             }
         }


