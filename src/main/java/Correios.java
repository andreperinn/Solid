public class Correios implements Frete{


    double pesoKg;
    Long distanciaKM;

    public Correios( double pesoKg, Long distanciaKM) {
        this.pesoKg = pesoKg;
        this.distanciaKM = distanciaKM;
    }



    @Override
    public double dfe(double peso, Long distanciaKM) {
        double resultado;
        resultado = 12 + (1.50 * pesoKg) +  (0.05 * distanciaKM);
        return resultado;
    }
}
