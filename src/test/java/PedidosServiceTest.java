import org.example.Cupom;
import org.example.Pedidos;
import org.example.PedidosService;
import org.junit.Assert;
import org.junit.Test;

public class PedidosServiceTest {
    private final PedidosService ps = new PedidosService();
    private static final double DELTA = 0.00001;

    @Test (expected = IllegalArgumentException.class)
    public void validarPedidoVazio(){
        ps.RegrasPedido(
                new Pedidos(0, null, null, 0),
                new Cupom(true, 0.1, 10, "12/12/2025"));
    }

    @Test (expected = IllegalArgumentException.class)
    public void validarPedidoSemEstoque(){
        ps.RegrasPedido(
                new Pedidos(100, "vestimenta", "sul", 50),
                new Cupom(true, 0.1, 10, "12/12/2025"));
    }

    @Test
    public void validarPedidoComCupom(){
        Pedidos p = new Pedidos(100, "vestimenta", "sul", 5);
        Cupom c = new Cupom(true, 0.1, 10, "12/12/2025");
        Assert.assertEquals(110.0, ps.RegrasPedido(p, c), DELTA);
    }

    @Test
    public void validarPedidoSemCupom(){
        Pedidos p = new Pedidos(100, "vestimenta", "sul", 5);
        Cupom c = new Cupom(false, 0.1, 10, "12/12/2025");
        Assert.assertEquals(119.0, ps.RegrasPedido(p, c), DELTA);
    }

    @Test
    public void validarPedidoCupomExpirado(){
        Pedidos p = new Pedidos(100, "vestimenta", "sul", 5);
        Cupom c = new Cupom(true, 0.1, 10, "12/01/2025");
        Assert.assertEquals(119.0, ps.RegrasPedido(p, c), DELTA);
    }

    @Test
    public void validarPedidoCupomDescontoMaximo(){
        Pedidos p = new Pedidos(100, "vestimenta", "sul", 5);
        Cupom c = new Cupom(true, 0.1, 5, "12/10/2025");
        Assert.assertEquals(115.0, ps.RegrasPedido(p, c), DELTA);
    }

    @Test
    public void validarPedidoEletronico(){
        Pedidos p = new Pedidos(100, "eletronico", "sul", 5);
        Cupom c = new Cupom(false, 0.1, 10, "12/01/2025");
        Assert.assertEquals(137.0, ps.RegrasPedido(p, c), DELTA);
    }

    @Test
    public void validarPedidoComFreteGratis() {
        Pedidos p = new Pedidos(250, "vestimenta", "sul", 5);
        Cupom c = new Cupom(false, 0.1, 10, "12/12/2025");
        Assert.assertEquals(247.5, ps.RegrasPedido(p, c), DELTA);
    }

    @Test
    public void validarPedidoFreteInterior() {
        Pedidos p = new Pedidos(100, "vestimenta", "interior", 5);
        Cupom c = new Cupom(false, 0.1, 10, "12/12/2025");
        Assert.assertEquals(129.0, ps.RegrasPedido(p, c), DELTA);
    }

    @Test
    public void validarPedidoFretePadrao() {
        Pedidos p = new Pedidos(100, "vestimenta", "sul", 5);
        Cupom c = new Cupom(false, 0.1, 10, "12/12/2025");
        Assert.assertEquals(119.0, ps.RegrasPedido(p, c), DELTA);
    }

    @Test(expected = IllegalArgumentException.class)
    public void validarPedidoValorAbaixoMinimo() {
        Pedidos p = new Pedidos(5, "vestimenta", "sul", 1);
        Cupom c = new Cupom(false, 0.1, 10, "12/12/2025");
        ps.RegrasPedido(p, c);
    }


}
