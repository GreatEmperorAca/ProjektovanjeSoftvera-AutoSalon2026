/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Proba
 */
public class FizickoLice extends Kupac implements Serializable, domen.DomainObject<Kupac> {
    
    private String jmbg;
    private String adresa;

    public FizickoLice() {
    }

    public FizickoLice(String jmbg, String adresa, int idKupac, String imeKupca, String telefon, String email, String tip) {
        super(idKupac, imeKupca, telefon, email, tip);
        this.jmbg = jmbg;
        this.adresa = adresa;
    }

    

   

   

    public String getJmbg() {
        return jmbg;
    }

    public void setJmbg(String jmbg) {
        this.jmbg = jmbg;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final FizickoLice other = (FizickoLice) obj;
        return Objects.equals(this.jmbg, other.jmbg);
    }

    @Override
    public String toString() {
        return "FizickoLice{" + "jmbg=" + jmbg + ", adresa=" + adresa + '}';
    }

   
    
    
    
     //crud interfejs implementacija

    @Override
    public String getInsertQuery() {
        return "INSERT INTO fizickolice (idKupac,jmbg,adresa) VALUES (?,?,?)";
    }

    @Override
    public void fillInsertStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, getIdKupac());
        ps.setString(2, jmbg);
        ps.setString(3, adresa);
    }

    @Override
    public String getUpdateQuery() {
       return "UPDATE fizickolice SET jmbg=?, adresa=? where idKupac=?";
    }

    @Override
    public void fillUpdateStatement(PreparedStatement ps) throws SQLException {
        ps.setString(1, jmbg);
        ps.setString(2, adresa);
        ps.setInt(3, getIdKupac());
    }

    @Override
    public String getDeleteQuery() {
       return "DELETE FROM fizickolice WHERE idKupac=?";
    }

    @Override
    public void fillDeleteStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, getIdKupac());
    }

    //////////////////////////Select
    
    
    @Override
    public String getSelectQuery() {
       return "SELECT fl.*, k.* "
                + "FROM fizickolice fl "
                + "JOIN kupac k ON fl.idKupac = k.idKupac "
                + "WHERE fl.idKupac=?";
    }

    @Override
    public void fillSelectStatement(PreparedStatement ps) throws SQLException {
         ps.setInt(1, getIdKupac());
    }

    @Override
    public FizickoLice createFromResultSet(ResultSet rs) throws SQLException {
     if (!rs.next()) {
            return null; // nema zapisa u bazi
        }
        
        return new FizickoLice(
        
        rs.getString("jmbg"),
        rs.getString("adresa"),
                
        rs.getInt("idKupac"),
        rs.getString("imeKupca"),
        rs.getString("telefon"),
        rs.getString("email"),
        rs.getString("tip")
       
        );
    }

    @Override
    public String getSelectAllQuery() {
          return "SELECT fl.*, k.* "
                + "FROM fizickolice fl "
                + "JOIN kupac k ON fl.idKupac = k.idKupac ";
    }

    @Override
    public void fillSelectAllStatement(PreparedStatement ps) throws SQLException {
        //nema param
    }


    @Override
public List<Kupac> createListFromResultSet(ResultSet rs) throws SQLException {

    List<Kupac> lista = new ArrayList<>();

    while (rs.next()) {

        FizickoLice fl = new FizickoLice(
                rs.getString("jmbg"),
                rs.getString("adresa"),
                rs.getInt("idKupac"),
                rs.getString("imeKupca"),
                rs.getString("telefon"),
                rs.getString("email"),
                rs.getString("tip")
        );

        lista.add(fl);
    }

    return lista;
}
   
   
    
    
}
