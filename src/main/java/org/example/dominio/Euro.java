package org.example.dominio;

public class Euro extends Moeda{

    public Euro(double valor) {
        this.valor = valor;
    }

    @Override
    public String info() {
        return toString();
    }

    @Override
    public Double converter() {
        Double valorEuro = 6.27;
        return valor * valorEuro;
    }

    @Override
    public String toString() {
        return "Cotação atual: 6.27. Valor da moeda: " + valor;
    }
}
