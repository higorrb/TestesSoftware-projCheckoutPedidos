package org.example;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class PedidosService {


    private static final double IMPOSTO_ELETRONICO = 0.18;
    private static final double CASHBACK = 0.01;
    private static final double FRETE_PADRAO = 20;
    private static final double FRETE_INTERIOR = 30;
    private static final double QUANTIDADE_ESTOQUE = 15;
    private static final double TOTAL_FINAL = 10;


    public double RegrasPedido(Pedidos pedido, Cupom cupom){
        double subtotal = pedido.getValorItens();
        double valor_frete = 0.0;
        double TETO_DESCONTO = cupom.getMaximo_desconto();



        //REGRA 1 = VALIDAÇÃO
        validar(pedido);


        //REGRA 2 = APLICANDO CUPOM
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dataExpiracao = LocalDate.parse(cupom.getData_expiracao(), formatter);

        if(cupom.isPossui_cupom() && LocalDate.now().isBefore(dataExpiracao)){
            if (subtotal * cupom.getPorcentual() >= TETO_DESCONTO){
                subtotal = subtotal - TETO_DESCONTO;
            }
            else{
                subtotal += pedido.getValorItens() * cupom.getPorcentual();
            }
        }


        //REGRA 3 = APLICANDO IMPOSTO NA CATEGORIA ELETRONICO
        if (pedido.getCategoria().equals("eletronico")){
            subtotal += pedido.getValorItens() * IMPOSTO_ELETRONICO;
        }

        //REGRA 4: CASHBACK PARA NAO CUPOM
        if (!cupom.isPossui_cupom() || LocalDate.now().isAfter(dataExpiracao)){
            subtotal -= pedido.getValorItens() * CASHBACK;
        }


        //REGRA 5 = CALCULANDO FRETE
        if (subtotal >= 200){
            valor_frete = 0.0;
        }
        else{
            if (pedido.getRegiao().equals("interior")){
                valor_frete = FRETE_INTERIOR;
            }
            else{
                valor_frete = FRETE_PADRAO;
            }
        }
        subtotal += valor_frete;




        //REGRA 6 = VALIDAR VALOR FINAL
        if (subtotal >= TOTAL_FINAL){
            return subtotal;
        }
        else{
            throw new IllegalArgumentException("Pedido com valor abaixo do minimo");
        }


    }


    private void validar(Pedidos pedido){
        if (pedido.getValorItens() == 0)
            throw new IllegalArgumentException("Valor do pedido não pode ser zero");
        if (pedido.getQuantidade_produtos() >= QUANTIDADE_ESTOQUE)
            throw new IllegalArgumentException("Estoque insuficiente");
    }


}


