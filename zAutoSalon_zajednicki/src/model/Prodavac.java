/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.DomainObject;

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
public class Prodavac implements Serializable, domen.DomainObject<Prodavac> {
    private int idProdavac;
    private String imePrezime;
    private String telefon;
    private String email;
    private String korisnickoIme;
    private String sifra;

    public Prodavac() {
    }

    public Prodavac(int idProdavac, String imePrezime, String telefon, String email, String korisnickoIme, String sifra) {
        this.idProdavac = idProdavac;
        this.imePrezime = imePrezime;
        this.telefon = telefon;
        this.email = email;
        this.korisnickoIme = korisnickoIme;
        this.sifra = sifra;
    }

    public int getIdProdavac() {
        return idProdavac;
    }

    public void setIdProdavac(int idProdavac) {
        this.idProdavac = idProdavac;
    }

    public String getImePrezime() {
        return imePrezime;
    }

    public void setImePrezime(String imePrezime) {
        this.imePrezime = imePrezime;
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

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

    @Override
    public String toString() {
        return "Prodavac" + " " + imePrezime;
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
        final Prodavac other = (Prodavac) obj;
        if (this.idProdavac != other.idProdavac) {
            return false;
        }
        if (!Objects.equals(this.imePrezime, other.imePrezime)) {
            return false;
        }
        if (!Objects.equals(this.telefon, other.telefon)) {
            return false;
        }
        if (!Objects.equals(this.email, other.email)) {
            return false;
        }
        if (!Objects.equals(this.korisnickoIme, other.korisnickoIme)) {
            return false;
        }
        return Objects.equals(this.sifra, other.sifra);
    }

    
    @Override
    public String getInsertQuery() {
        return "INSERT INTO prodavac (imePrezime,telefon,email,korisnickoIme,sifra) VALUES (?,?,?,?,?)";
    }

    @Override
    public void fillInsertStatement(PreparedStatement ps) throws SQLException {
        ps.setString(1, imePrezime);
        ps.setString(2, telefon);
        ps.setString(3, email);
        ps.setString(4, korisnickoIme);
        ps.setString(5, sifra);
       
    }

    @Override
    public String getUpdateQuery() {
       return "UPDATE prodavac SET imePrezime=?, telefon=?, email=?, korisnickoIme=?, sifra=? WHERE idProdavac=?";
    }

    @Override
    public void fillUpdateStatement(PreparedStatement ps) throws SQLException {
        ps.setString(1, imePrezime);
        ps.setString(2, telefon);
        ps.setString(3, email);
        ps.setString(4, korisnickoIme);
        ps.setString(5, sifra);
        ps.setInt(6, idProdavac);
    }

    @Override
    public String getDeleteQuery() {
        return "DELETE FROM prodavac WHERE idProdavac=?";
    }

    @Override
    public void fillDeleteStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, idProdavac);
    }

    @Override
    public String getSelectQuery() {
        if (idProdavac == 0) {
            return "SELECT * FROM prodavac WHERE korisnickoIme = ? AND sifra = ?";
        } else {
        return "SELECT * FROM prodavac WHERE idProdavac=?";
        }
    }

    @Override
    public void fillSelectStatement(PreparedStatement ps) throws SQLException {
        if (idProdavac == 0) {
            ps.setString(1, korisnickoIme);
            ps.setString(2, sifra);
        }else{
            ps.setInt(1, idProdavac);
        }
        
        
    }

    @Override
    public Prodavac createFromResultSet(ResultSet rs) throws SQLException {
       
       if(rs.next()){ 
        return new Prodavac(
        rs.getInt("idProdavac"),
        rs.getString("imePrezime"),
        rs.getString("telefon"),
        rs.getString("email"),
        rs.getString("korisnickoIme"),
        rs.getString("sifra")
        );
       }
       return null;
    }

    @Override
    public String getSelectAllQuery() {
        return "SELECT * FROM prodavac";
    }

    @Override
    public void fillSelectAllStatement(PreparedStatement ps) throws SQLException {
        //
    }

    @Override
    public List<Prodavac> createListFromResultSet(ResultSet rs) throws SQLException {
        List<Prodavac> lista = new ArrayList<>();
        
        
        while(rs.next()){
        lista.add(new Prodavac(
        rs.getInt("idProdavac"),
        rs.getString("imePrezime"),
        rs.getString("telefon"),
        rs.getString("email"),
        rs.getString("korisnickoIme"),
        rs.getString("sifra")
        ));
        }
        return lista;
    }

   
    
    
}
