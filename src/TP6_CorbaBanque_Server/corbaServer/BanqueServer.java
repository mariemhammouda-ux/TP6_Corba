
package corbaServer;

import corbaBanque.*;
import service.BanqueImpl;

import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

import javax.naming.Context;
import javax.naming.InitialContext;

public class BanqueServer {

    public static void main(String[] args) {

        try {
            // Initialisation ORB
            ORB orb = ORB.init(args, null);

            // Recuperation RootPOA
            POA rootPOA = POAHelper.narrow(
                    orb.resolve_initial_references("RootPOA")
            );

            // Activation POAManager
            rootPOA.the_POAManager().activate();

            // Creation du servant
            BanqueImpl servant = new BanqueImpl();

            // Reference distante
            org.omg.CORBA.Object ref =
                    rootPOA.servant_to_reference(servant);

            IBanqueRemote banqueRef =
                    IBanqueRemoteHelper.narrow(ref);

            // Enregistrement JNDI
            Context ctx = new InitialContext();
            ctx.rebind("Banque", banqueRef);

            System.out.println("Serveur Banque demarre !");
            System.out.println("Objet Banque enregistre !");

            // Attente des requetes
            orb.run();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
