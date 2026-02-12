// Polimorfismo de Sobrecarga

public class Calculadora {
    public int somar(int a, int b){
        return a + b;
    }

    public double somar(double a, double b){
        return a + b;
    }

    public int somar(int a, int b, int c){
        return a + b + c;
    }

    public static void main(String[] args) {
        Calculadora conta = new Calculadora();
        System.out.println(conta.somar(2, 6));
        System.out.println(conta.somar(12.5, 95.2));
        System.out.println(conta.somar(3, 8, 77));
    }
}
