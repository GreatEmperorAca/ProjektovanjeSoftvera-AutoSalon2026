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
public class Prodavnica implements Serializable,domen.DomainObject<Prodavnica> {
    
    private int idProdavnica;
    private String naziv;
    private String adresa;

    public Prodavnica() {
    }

    public Prodavnica(int idProdavnica, String naziv, String adresa) {
        this.idProdavnica = idProdavnica;
        this.naziv = naziv;
        this.adresa = adresa;
    }

    

    public int getIdProdavnica() {
        return idProdavnica;
    }

    public void setIdProdavnica(int idProdavnica) {
        this.idProdavnica = idProdavnica;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    
    @Override
    public int hashCode() {
        int hash = 3;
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
        final Prodavnica other = (Prodavnica) obj;
        return Objects.equals(this.naziv, other.naziv);
    }

    @Override
    public String toString() {
        return "Prodavnica{" + "naziv=" + naziv + '}';
    }

    @Override
    public String getInsertQuery() {
        return "INSERT INTO prodavnica (naziv,adresa) VALUES (?,?)";
    }

    @Override
    public void fillInsertStatement(PreparedStatement ps) throws SQLException {
        ps.setString(1, naziv);
        ps.setString(2, adresa);
    }

    @Override
    public String getUpdateQuery() {
       return "UPDATE prodavnica SET naziv=?, adresa=? WHERE idProdavnica=?";
    }

    @Override
    public void fillUpdateStatement(PreparedStatement ps) throws SQLException {
        ps.setString(1, naziv);
        ps.setString(2, adresa);
        ps.setInt(3, idProdavnica);
    }

    @Override
    public String getDeleteQuery() {
        return "DELETE FROM prodavnica WHERE idProdavnica=?";
    }

    @Override
    public void fillDeleteStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, idProdavnica);
    }

    @Override
    public String getSelectQuery() {
        return "SELECT * FROM prodavnica WHERE idProdavnica=?";
    }

    @Override
    public void fillSelectStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, idProdavnica);
    }

    @Override
    public Prodavnica createFromResultSet(ResultSet rs) throws SQLException {
        
        return new Prodavnica(
        rs.getInt("idProdavnica"),
        rs.getString("naziv"),
        rs.getString("adresa")
        
        );
        
       
    }

    @Override
    public String getSelectAllQuery() {
       return "SELECT * FROM prodavnica";
    }

    @Override
    public void fillSelectAllStatement(PreparedStatement ps) throws SQLException {
       //
    }

    @Override
    public List<Prodavnica> createListFromResultSet(ResultSet rs) throws SQLException {
        List<Prodavnica> lista = new ArrayList<>();
        
        while(rs.next()){
        lista.add(new Prodavnica(
        rs.getInt("idProdavnica"),
        rs.getString("naziv"),
        rs.getString("adresa")
        
        ));
        }
        return lista;
    }
    
    
}
