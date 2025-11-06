package control;

import model.Adicao;
import model.Calculadora;

public class Programa {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        calc.setEstrategia(new Adicao());
        calc.calcular(2.0, 3.0);
    }
}