package org.example.servico;

import org.example.dominio.Dolar;
import org.example.dominio.Euro;
import org.example.dominio.Moeda;
import org.example.dominio.Real;

import java.util.ArrayList;

public class Cofrinho {

    private ArrayList<Moeda> listaMoedas = new ArrayList<>();

    public void adicionar(Moeda moeda) {
        listaMoedas.add(moeda);
    }

    public void remover(String tipo, Double valor) {
        for (int i = 0; i < listaMoedas.size(); i++) {
            Moeda m = listaMoedas.get(i);
            if (m.getClass().getSimpleName().equalsIgnoreCase(tipo) && m.getValor().equals(valor)) {
                listaMoedas.remove(i);
                System.out.println("Moeda removida com sucesso!");
                return;
            }
        }
        System.out.println("Moeda não encontrada no cofrinho.");
    }


    public void listagemMoedas() {
        Double totalReal = 0.0;
        Double totalEuro = 0.0;
        Double totalDolar = 0.0;

        for (Moeda m : listaMoedas) {
            if (m instanceof Real) {
                totalReal += m.getValor();
            } else if (m instanceof Euro) {
                totalEuro += m.getValor();
            } else if (m instanceof Dolar) {
                totalDolar += m.getValor();
            }
        }

        System.out.println("Real - " + totalReal);
        System.out.println("Dolar - " + totalDolar);
        System.out.println("Euro - " + totalEuro);
    }

    public Double totalConvertido() {
        double total = 0.0;
        for (Moeda m : listaMoedas) {
            total += m.converter();
        }
        return total;
    }
}