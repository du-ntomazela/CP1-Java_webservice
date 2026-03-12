package br.com.fiap.winery;

import jakarta.xml.ws.Endpoint;

public class Loader {

    public static void main(String[] args) {
        WineStockServiceImplementation wineStock = new WineStockServiceImplementation();
        System.out.println("Publicando webservices... ");
        Endpoint.publish("http://localhost:8080/WineStockService", wineStock);
        System.out.println("Webservices publicados com sucesso!");




    }
}
