public class main {

    public static void main(String[] args) {

        Calculadora calc = new Calculadora();

        System.out.println("Suma: "
                + calc.sumar(9, 5));

        System.out.println("Resta: "
                + calc.restar(17, 5));

        System.out.println("Multiplicación: "
                + calc.multiplicar(16, 3));

        System.out.println("División: "
                + calc.dividir(10, 4));
    }
}