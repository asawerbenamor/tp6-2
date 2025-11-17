package rmiClient;

import rmiService.IConversion;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            IConversion conversionService = (IConversion) registry.lookup("ConversionService");
            double montant = 500;
            double resultat = conversionService.convertirMontant(montant);
            System.out.println("Montant initial : " + montant);
            System.out.println("Montant converti : " + resultat);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
