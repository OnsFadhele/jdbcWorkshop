package tn.esprit.test;

import tn.esprit.entities.Personne;
import tn.esprit.services.ServicePersonne;
import tn.esprit.utils.MyDatabase;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        /*MyDatabase dbconn= MyDatabase.getInstance();
        MyDatabase dbconn2=MyDatabase.getInstance();
        System.out.println(dbconn);
        System.out.println(dbconn2);*/
        Personne p = new Personne(1,"ons","fadhel",26);
        Personne p2 = new Personne("chaima","hichri",25);
        ServicePersonne sp= new ServicePersonne();
        //sp.ajouter(p);
        //sp.ajouter(p2);
        //sp.modifier(p);
        //System.out.println(sp.getAll());
        //sp.supprimer(2);
        //System.out.println(sp.getAll());



    }
}