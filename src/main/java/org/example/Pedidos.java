package org.example;


public class Pedidos {




    private double valorItens;
    private String Categoria;
    private String Regiao;
    private int Quantidade_produtos;


    public Pedidos(){}

    public Pedidos(double valorItens, String categoria, String regiao, int quantidade_produtos) {
        this.valorItens = valorItens;
        Categoria = categoria;
        Regiao = regiao;
        Quantidade_produtos = quantidade_produtos;
    }


    public double getValorItens() {
        return valorItens;
    }


    public void setValorItens(double valorItens) {
        this.valorItens = valorItens;
    }


    public String getCategoria() {
        return Categoria;
    }


    public void setCategoria(String categoria) {
        Categoria = categoria;
    }


    public String getRegiao() {
        return Regiao;
    }


    public void setRegiao(String regiao) {
        Regiao = regiao;
    }


    public int getQuantidade_produtos() {
        return Quantidade_produtos;
    }


    public void setQuantidade_produtos(int quantidade_produtos) {
        Quantidade_produtos = quantidade_produtos;
    }
}
