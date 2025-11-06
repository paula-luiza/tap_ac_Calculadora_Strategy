import .Calculadora;
import .Adicao;
import .Subtracao;

public class Main
{
	public static void main(String[] args) {
		Calculadora calc = new Calculadora();
		calc.setEstrategia(new Adicao());
		calc.calcular(2.0,3.0);
	}
}