public class Motoboy implements Frete{

    double pesoKg;
    double distanciaKM;

    public Motoboy( double pesoKg, double distanciaKM) {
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
