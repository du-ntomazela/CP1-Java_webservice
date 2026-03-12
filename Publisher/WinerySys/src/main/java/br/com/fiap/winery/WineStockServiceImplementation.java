package br.com.fiap.winery;

import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.fiap.winery.WineStockService")
public class WineStockServiceImplementation implements WineStockService {
    @Override
    public String getMenu() {
        return "Cabernet Sauvignon - Uva: Cabernet Sauvignon\n" +
                "Merlot - Uva: Merlot\n" +
                "Pinot Noir - Uva: Pinot Noir\n" +
                "Malbec - Uva: Malbec\n" +
                "Chardonnay - Uva: Chardonnay";
    }

    @Override
    public String placeOrder(String name, int quantity) {
        return "Pedido confirmado!";
    }
}
