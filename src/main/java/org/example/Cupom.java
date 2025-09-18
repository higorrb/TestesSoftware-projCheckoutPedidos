package org.example;


public class Cupom {


    private boolean Possui_cupom;
    private double porcentual;
    private double maximo_desconto;
    private String data_expiracao;


    public Cupom(boolean possui_cupom, double porcentual, double maximo_desconto, String data_expiracao) {
        this.Possui_cupom = possui_cupom;
        this.porcentual = porcentual;
        this.maximo_desconto = maximo_desconto;
        this.data_expiracao = data_expiracao;
    }


    public boolean isPossui_cupom() {
        return Possui_cupom;
    }


    public void setPossui_cupom(boolean possui_cupom) {
        Possui_cupom = possui_cupom;
    }


    public double getPorcentual() {
        return porcentual;
    }


    public void setPorcentual(double porcentual) {
        this.porcentual = porcentual;
    }


    public double getMaximo_desconto() {
        return maximo_desconto;
    }


    public void setMaximo_desconto(double maximo_desconto) {
        this.maximo_desconto = maximo_desconto;
    }


    public String getData_expiracao() {
        return data_expiracao;
    }


    public void setData_expiracao(String data_expiracao) {
        this.data_expiracao = data_expiracao;
    }
}
