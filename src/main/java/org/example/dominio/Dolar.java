package org.example.dominio;

public class Dolar extends Moeda{

    public Dolar(Double valor) {
        this.valor = valor;
    }

    @Override
    public String info() {
        return toString();
    }

    @Override
    public Double converter() {
        Double valorDolar = 5.34;
        return valor * valorDolar;
    }

    @Override
    public String toString() {
        return "Cotação atual: 5.34. Valor da moeda: " + valor;
    }
}
