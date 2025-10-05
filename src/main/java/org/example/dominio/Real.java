package org.example.dominio;

public class Real extends Moeda {

    public Real(Double valor) {
        this.valor = valor;
    }

    @Override
    public String info() {
        return toString();
    }

    @Override
    public Double converter() {
        return valor;
    }


    @Override
    public String toString() {
        return "Cotação atual: 1.00. Valor da moeda: " + valor;
    }
}
