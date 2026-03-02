public class Transportadora implements Frete {

    double pesoKg;
    Long distanciaKM;

    public Transportadora( double pesoKg, long distanciaKM) {
        this.pesoKg = pesoKg;
        this.distanciaKM = distanciaKM;
    }



    @Override
    public double dfe(double peso, Long distanciaKM) {
        double resultado;
        resultado = 20 + (1.00 * pesoKg) +  (0.03 * distanciaKM);

        if(pesoKg > 50.0){
            return resultado * 0.9;
        }
        return resultado;
    }
}
