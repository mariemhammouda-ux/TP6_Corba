
package service;

import corbaBanque.*;
import java.util.ArrayList;

public class BanqueImpl extends IBanqueRemotePOA {

    private ArrayList<Compte> comptes = new ArrayList<>();

    // 1. Creer un compte
    @Override
    public void creerCompte(Compte cpte) {

        if (getCompteParCode(cpte.code) != null) {
            System.out.println("Compte deja existant !");
            return;
        }

        comptes.add(cpte);
        System.out.println("Compte cree avec succes !");
    }

    // 2. Verser une somme
    @Override
    public void verser(float mt, int code) {

        Compte cpte = getCompteParCode(code);

        if (cpte == null) {
            System.out.println("Compte introuvable !");
            return;
        }

        if (mt <= 0) {
            System.out.println("Montant invalide !");
            return;
        }

        cpte.solde += mt;
        System.out.println("Versement effectue !");
    }

    // 3. Retirer une somme
    @Override
    public void retirer(float mt, int code) {

        Compte cpte = getCompteParCode(code);

        if (cpte == null) {
            System.out.println("Compte introuvable !");
            return;
        }

        if (mt <= 0) {
            System.out.println("Montant invalide !");
            return;
        }

        if (cpte.solde < mt) {
            System.out.println("Solde insuffisant !");
            return;
        }

        cpte.solde -= mt;
        System.out.println("Retrait effectue !");
    }

    // 4. Consulter un compte
    @Override
    public Compte getCompte(int code) {
        return getCompteParCode(code);
    }

    // 5. Consulter tous les comptes
    @Override
    public Compte[] getComptes() {

        return comptes.toArray(new Compte[0]);
    }

    // 6. Conversion Euro vers DT
    @Override
    public double conversion(float mt) {

        return mt * 3.4;
    }

    // Methode interne de recherche
    private Compte getCompteParCode(int code) {

        for (Compte c : comptes) {

            if (c.code == code) {
                return c;
            }
        }

        return null;
    }
}
