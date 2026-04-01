package tn.esprit.services;

import tn.esprit.entities.Personne;
import tn.esprit.utils.MyDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ServicePersonne implements IService<Personne>{
    private Connection con;

    public ServicePersonne() {
        con= MyDatabase.getInstance().getConn();
    }

    @Override
    public void ajouter(Personne p) throws SQLException {
        String requete= "insert into personne(nom,prenom,age) values('"+p.getNom()+"','"+p.getPrenom()+"','"+p.getAge()+"')";
        Statement statement= con.createStatement();
        statement.executeUpdate(requete);
    }

    @Override
    public void supprimer(int id) throws SQLException {
        String requete= "delete from personne where id="+id;
        Statement statement= con.createStatement();
        statement.executeUpdate(requete);

    }

    @Override
    public void modifier(Personne p) throws SQLException {
        String requete= "update personne set nom=?,prenom=?,age=? where id=?";
        PreparedStatement preparedStatement= con.prepareStatement(requete);
        preparedStatement.setString(1,p.getNom());
        preparedStatement.setString(2,p.getPrenom());
        preparedStatement.setInt(3,p.getAge());
        preparedStatement.setInt(4,p.getId());
        preparedStatement.executeUpdate();


    }

    @Override
    public List getAll() throws SQLException {
        String requete= "select * from personne ";
        Statement statement= con.createStatement();
        ResultSet resultSet= statement.executeQuery(requete);
        List<Personne> personnes= new ArrayList<Personne>();
        while(resultSet.next()){
            Personne p= new Personne(resultSet.getString("nom"),resultSet.getString("prenom"),resultSet.getInt("age"));
            personnes.add(p);

        }
        return personnes;
    }
}
