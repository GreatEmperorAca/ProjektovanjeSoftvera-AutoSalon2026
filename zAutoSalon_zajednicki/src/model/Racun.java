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
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Proba
 */
public class Racun implements Serializable, DomainObject<Racun> {
    
    private int idRacun;
    private double iznosUkupno;
    private LocalDateTime datum;
    private String mesto;
    private Kupac kupac;
    private Prodavac prodavac;

    public Racun() {
    }

    public Racun(int idRacun, double iznosUkupno, LocalDateTime datum, String mesto, Kupac kupac, Prodavac prodavac) {
        this.idRacun = idRacun;
        this.iznosUkupno = iznosUkupno;
        this.datum = datum;
        this.mesto = mesto;
        this.kupac = kupac;
        this.prodavac = prodavac;
    }

   

    

    

    public int getIdRacun() {
        return idRacun;
    }

    public void setIdRacun(int idRacun) {
        this.idRacun = idRacun;
    }

    public double getIznosUkupno() {
        return iznosUkupno;
    }

    public void setIznosUkupno(double iznosUkupno) {
        this.iznosUkupno = iznosUkupno;
    }

    public LocalDateTime getDatum() {
        return datum;
    }

    public void setDatum(LocalDateTime datum) {
        this.datum = datum;
    }

    public String getMesto() {
        return mesto;
    }

    public void setMesto(String mesto) {
        this.mesto = mesto;
    }

    public Kupac getKupac() {
        return kupac;
    }

    public void setKupac(Kupac kupac) {
        this.kupac = kupac;
    }

    public Prodavac getProdavac() {
        return prodavac;
    }

    public void setProdavac(Prodavac prodavac) {
        this.prodavac = prodavac;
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
        final Racun other = (Racun) obj;
        if (Double.doubleToLongBits(this.iznosUkupno) != Double.doubleToLongBits(other.iznosUkupno)) {
            return false;
        }
        if (!Objects.equals(this.mesto, other.mesto)) {
            return false;
        }
        if (!Objects.equals(this.datum, other.datum)) {
            return false;
        }
        if (!Objects.equals(this.kupac, other.kupac)) {
            return false;
        }
        return Objects.equals(this.prodavac, other.prodavac);
    }

    @Override
    public String toString() {
        return "Racun{" + "iznosUkupno=" + iznosUkupno + ", datum=" + datum + ", mesto=" + mesto + ", kupac=" + kupac + ", prodavac=" + prodavac + '}';
    }
    
    

    @Override
    public String getInsertQuery() {
        return "INSERT INTO racun (iznosUkupno,datum,mesto,idKupac,idProdavac) VALUES (?,?,?,?,?)";
    }

    @Override
    public void fillInsertStatement(PreparedStatement ps) throws SQLException {
        ps.setDouble(1, iznosUkupno);
        ps.setTimestamp(2, java.sql.Timestamp.valueOf(datum));
        ps.setString(3, mesto);
        ps.setInt(4, kupac.getIdKupac());
        ps.setInt(5, prodavac.getIdProdavac());
    }

    @Override
    public String getUpdateQuery() {
        return "UPDATE racun SET iznosUkupno=?, datum=?, mesto=?, idKupac=?, idProdavac=? WHERE idRacun=?";
    }

    @Override
    public void fillUpdateStatement(PreparedStatement ps) throws SQLException {
        ps.setDouble(1, iznosUkupno);
        ps.setTimestamp(2, java.sql.Timestamp.valueOf(datum));
        ps.setString(3, mesto);
        ps.setInt(4, kupac.getIdKupac());
        ps.setInt(5, prodavac.getIdProdavac());
        ps.setInt(6, idRacun);
    }

    @Override
    public String getDeleteQuery() {
        return "DELETE FROM racun WHERE idRacun=?";
    }

    @Override
    public void fillDeleteStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, idRacun);
    }

    @Override
    public String getSelectQuery() {
        return """
           SELECT r.*,
                  p.idProdavac,
                  p.imePrezime,
                  p.telefon AS prodavacTelefon,
                  p.email AS prodavacEmail,
                  p.korisnickoIme,
                  p.sifra,

                  k.idKupac,
                  k.imeKupca,
                  k.telefon AS kupacTelefon,
                  k.email AS kupacEmail,
                  k.tip

           FROM racun r
           JOIN prodavac p ON r.idProdavac = p.idProdavac
           JOIN kupac k ON r.idKupac = k.idKupac
           WHERE r.idRacun=?
           """;
    }

    @Override
    public void fillSelectStatement(PreparedStatement ps) throws SQLException {
       ps.setInt(1, idRacun);
    }

    @Override
    public Racun createFromResultSet(ResultSet rs) throws SQLException {
       if(rs.next()){
           Prodavac p = new Prodavac(
            rs.getInt("idProdavac"),
            rs.getString("imePrezime"),
            rs.getString("prodavacTelefon"),
            rs.getString("prodavacEmail"),
            rs.getString("korisnickoIme"),
            rs.getString("sifra")
            );

            Kupac k = new Kupac(
                rs.getInt("idKupac"),
                rs.getString("imeKupca"),
                rs.getString("kupacTelefon"),
                rs.getString("kupacEmail"),
                rs.getString("tip")
            );
           
           return new Racun(
           rs.getInt("idRacun"),
           rs.getDouble("iznosUkupno"),
           rs.getTimestamp("datum").toLocalDateTime(),
           rs.getString("mesto"),
           k,
           p
           );
       }
       return null;
    }

    @Override
    public String getSelectAllQuery() {
        return """
           SELECT r.*,

                  p.idProdavac,
                  p.imePrezime,
                  p.telefon AS prodavacTelefon,
                  p.email AS prodavacEmail,
                  p.korisnickoIme,
                  p.sifra,

                  k.idKupac,
                  k.imeKupca,
                  k.telefon AS kupacTelefon,
                  k.email AS kupacEmail,
                  k.tip                           

           FROM racun r
           JOIN prodavac p ON r.idProdavac = p.idProdavac
           JOIN kupac k ON r.idKupac = k.idKupac
           """;
    }

    @Override
    public void fillSelectAllStatement(PreparedStatement ps) throws SQLException {
        //
    }

    @Override
    public List<Racun> createListFromResultSet(ResultSet rs) throws SQLException {
        List<Racun> lista = new ArrayList<>();
        
        while(rs.next()){
                        Prodavac p = new Prodavac(
                rs.getInt("idProdavac"),
                rs.getString("imePrezime"),
                rs.getString("prodavacTelefon"),
                rs.getString("prodavacEmail"),
                rs.getString("korisnickoIme"),
                rs.getString("sifra")
            );

            Kupac k = new Kupac(
                rs.getInt("idKupac"),
                rs.getString("imeKupca"),
                rs.getString("kupacTelefon"),
                rs.getString("kupacEmail"),
                rs.getString("tip")
            );
           
           Racun r = new Racun(
           rs.getInt("idRacun"),
           rs.getDouble("iznosUkupno"),
           rs.getTimestamp("datum").toLocalDateTime(),
           rs.getString("mesto"),
           k,
           p
           );
           lista.add(r);
        }
        return lista;
    }

   
}
