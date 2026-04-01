package tn.esprit.services;

import java.sql.SQLException;
import java.util.List;

public interface IService <O>{
    void ajouter(O o) throws SQLException;
    void supprimer(int id) throws SQLException;
    void modifier(O o) throws SQLException;
    List<O> getAll() throws SQLException;
}
