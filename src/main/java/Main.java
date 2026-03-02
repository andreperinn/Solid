public class Main {

    public static void main(String[] args) {

        Correios correio = new Correios(10,Long.parseLong("20"));
        System.out.println(CalculadoraFrete.calculaFrete(correio, 10, Long.parseLong("20")));

        Transportadora transportadora = new Transportadora(15,Long.parseLong("70"));
        System.out.println(CalculadoraFrete.calculaFrete(correio, 10, Long.parseLong("70")));

        System.out.println(CalculadoraFrete.calculaFrete(new Correios(), 10, Long.parseLong("70")));


    }
}
