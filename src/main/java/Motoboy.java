public class Motoboy implements Frete{

   @Override
   public Double dfe(Double peso, Integer distanciaKm){
   if(distanciaKm > 15.0){
       return -1.0;
   }
   if (peso > 10.0){
       return -1.0;
   }
   return 8.00 + (2.00 + distanciaKm);
   }
}
