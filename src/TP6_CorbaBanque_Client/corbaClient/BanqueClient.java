
package corbaClient;

import corbaBanque.*;

import javax.naming.Context;
import javax.naming.InitialContext;

public class BanqueClient {

    public static void main(String[] args) {

        try {

            // 1. Initialiser les proprietes JNDI
            Context ctx = new InitialContext();

            // 2. Recuperer la reference distante
            org.omg.CORBA.Object obj =
                    (org.omg.CORBA.Object) ctx.lookup("Banque");

            // 3. Narrow pour obtenir le Stub
            IBanqueRemote banque =
                    IBanqueRemoteHelper.narrow(obj);

            System.out.println("Connexion reussie !");

            // 4. Creer deux comptes
            Compte c1 = new Compte(1001, 500);
            Compte c2 = new Compte(1002, 1200);

            banque.creerCompte(c1);
            banque.creerCompte(c2);

            System.out.println("\n--- Creation ---");
            System.out.println("Deux comptes crees.");

            // 5. Verser
            banque.verser(200, 1001);

            System.out.println("\n--- Versement ---");
            System.out.println("200 DT verses.");

            // 6. Retirer
            banque.retirer(100, 1001);

            System.out.println("\n--- Retrait ---");
            System.out.println("100 DT retires.");

            // 7. Consulter un compte
            Compte c = banque.getCompte(1001);

            System.out.println("\n--- Consultation ---");

            if (c != null) {
                System.out.println("Code : " + c.code);
                System.out.println("Solde : " + c.solde + " DT");
            } else {
                System.out.println("Compte introuvable.");
            }

            // 8. Consulter tous les comptes
            Compte[] tab = banque.getComptes();

            System.out.println("\n--- Tous les comptes ---");

            for (Compte cp : tab) {

                System.out.println(
                        "Code : " + cp.code +
                                " | Solde : " + cp.solde + " DT"
                );
            }

            // 9. Conversion
            double resultat = banque.conversion(100);

            System.out.println("\n--- Conversion ---");
            System.out.println("100 Euro = " + resultat + " DT");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
