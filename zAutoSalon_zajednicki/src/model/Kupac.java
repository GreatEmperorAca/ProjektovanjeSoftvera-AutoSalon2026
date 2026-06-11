/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import domen.DomainObject;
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
public class Kupac implements Serializable, domen.DomainObject<Kupac> {
    private int idKupac;
    private String imeKupca;
    private String telefon;
    private String email;

    private String tip;
    public Kupac() {
    }

    public Kupac(int idKupac, String imeKupca, String telefon, String email, String tip) {
        this.idKupac = idKupac;
        this.imeKupca = imeKupca;
        this.telefon = telefon;
        this.email = email;
        this.tip = tip;
    }

   

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    

    public int getIdKupac() {
        return idKupac;
    }

    public void setIdKupac(int idKupac) {
        this.idKupac = idKupac;
    }

    public String getImeKupca() {
        return imeKupca;
    }

    public void setImeKupca(String imeKupca) {
        this.imeKupca = imeKupca;
    }
    
    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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
        final Kupac other = (Kupac) obj;
        if (!Objects.equals(this.imeKupca, other.imeKupca)) {
            return false;
        }
        if (!Objects.equals(this.telefon, other.telefon)) {
            return false;
        }
        return Objects.equals(this.email, other.email);
    }

    @Override
    public String toString() {
        return "Kupac"+" " + imeKupca;
    }

  
   
    
    //crud interfejs implementacija

    @Override
    public String getInsertQuery() {
        return "INSERT INTO kupac (imeKupca,telefon,email,tip) VALUES (?,?,?,?)";
    }

    @Override
    public void fillInsertStatement(PreparedStatement ps) throws SQLException {
        ps.setString(1, imeKupca);
        ps.setString(2, telefon);
        ps.setString(3, email);
        ps.setString(4, tip);
    }

    @Override
    public String getUpdateQuery() {
       return "UPDATE kupac SET imeKupca=?,telefon=?,email=? where idKupac=?"; //UPDATE kupacSET imeKupca=?, telefon=?, email=?, tip=? WHERE idKupac=?
    }

    @Override
    public void fillUpdateStatement(PreparedStatement ps) throws SQLException {
        System.out.println("UPDATE ID = " + idKupac);
        ps.setString(1, imeKupca);
        ps.setString(2, telefon);
        ps.setString(3, email);
        ps.setInt(4, idKupac);
    }

    @Override
    public String getDeleteQuery() {
       return "DELETE FROM kupac WHERE idKupac=?";
    }

    @Override
    public void fillDeleteStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, idKupac);
    }

    //////////////////////////Select
    
    
    @Override
    public String getSelectQuery() {
       return "SELECT * FROM kupac WHERE idKupac=?";
    }

    @Override
    public void fillSelectStatement(PreparedStatement ps) throws SQLException {
         ps.setInt(1, idKupac);
    }

    @Override
    public Kupac createFromResultSet(ResultSet rs) throws SQLException {
        return new Kupac(
        rs.getInt("idKupac"),
        rs.getString("imeKupca"),
        rs.getString("telefon"),
        rs.getString("email"),
        rs.getString("tip")
        );
    }

    @Override
    public String getSelectAllQuery() {
         return "SELECT * FROM kupac";
    }

    @Override
    public void fillSelectAllStatement(PreparedStatement ps) throws SQLException {
        //nema param
    }

    @Override
    public List<Kupac> createListFromResultSet(ResultSet rs) throws SQLException {
        List<Kupac> lista = new ArrayList<>();

        while (rs.next()) {
            lista.add(new Kupac(
                    rs.getInt("idKupac"),
                    rs.getString("imeKupca"),
                    rs.getString("telefon"),
                    rs.getString("email"),
                    rs.getString("tip")
            ));
        }
        return lista;
    }
    
    
    
}
