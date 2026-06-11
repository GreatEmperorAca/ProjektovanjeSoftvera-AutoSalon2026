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
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Proba
 */
public class Vozilo implements Serializable, DomainObject<Vozilo> {
    
    private int idVozilo;
    private String marka;
    private String model;
    private int godinaProizvodnje;
    private double cena;
    private double kubikaza;
    private VrstaPogona pogon;
    private double snagaMotora;
    private VrstaGoriva gorivo;

    public Vozilo() {
    }

    public Vozilo(int idVozilo, String marka, String model, int godinaProizvodnje, double cena, 
            double kubikaza, VrstaPogona pogon, double snagaMotora, VrstaGoriva gorivo) 
    {
        this.idVozilo = idVozilo;
        this.marka = marka;
        this.model = model;
        this.godinaProizvodnje = godinaProizvodnje;
        this.cena = cena;
        this.kubikaza = kubikaza;
        this.pogon = pogon;
        this.snagaMotora = snagaMotora;
        
        this.gorivo = gorivo;
    }

    public int getIdVozilo() {
        return idVozilo;
    }

    public void setIdVozilo(int idVozilo) {
        this.idVozilo = idVozilo;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getGodinaProizvodnje() {
        return godinaProizvodnje;
    }

    public void setGodinaProizvodnje(int godinaProizvodnje) {
        this.godinaProizvodnje = godinaProizvodnje;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public double getKubikaza() {
        return kubikaza;
    }

    public void setKubikaza(double kubikaza) {
        this.kubikaza = kubikaza;
    }

    public VrstaPogona getPogon() {
        return pogon;
    }

    public void setPogon(VrstaPogona pogon) {
        this.pogon = pogon;
    }

    public double getSnagaMotora() {
        return snagaMotora;
    }

    public void setSnagaMotora(double snagaMotora) {
        this.snagaMotora = snagaMotora;
    }

    public double getSnagaUkW() {
        return snagaMotora * 0.7457;
    }

    
    public VrstaGoriva getGorivo() {
        return gorivo;
    }

    public void setGorivo(VrstaGoriva gorivo) {
        this.gorivo = gorivo;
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
        final Vozilo other = (Vozilo) obj;
        if (Double.doubleToLongBits(this.kubikaza) != Double.doubleToLongBits(other.kubikaza)) {
            return false;
        }
        if (Double.doubleToLongBits(this.snagaMotora) != Double.doubleToLongBits(other.snagaMotora)) {
            return false;
        }
        if (!Objects.equals(this.marka, other.marka)) {
            return false;
        }
        if (!Objects.equals(this.model, other.model)) {
            return false;
        }
        if (!Objects.equals(this.godinaProizvodnje, other.godinaProizvodnje)) {
            return false;
        }
        if (this.pogon != other.pogon) {
            return false;
        }
        return this.gorivo == other.gorivo;
    }

    @Override
    public String toString() {
        return marka + " "+ model + "," + godinaProizvodnje + ", " + cena + "eur";
    }

    
    
    
    
    
    @Override
    public String getInsertQuery() {
       return "INSERT INTO vozilo (marka,model,godinaProizvodnje,cena,kubikaza,pogon,snagaMotora,gorivo) "
               + "VALUES (?,?,?,?,?,?,?,?)";
    }

    @Override
    public void fillInsertStatement(PreparedStatement ps) throws SQLException {
       ps.setString(1, marka);
       ps.setString(2, model);
       ps.setInt(3, godinaProizvodnje);
       ps.setDouble(4, cena);
       ps.setDouble(5, kubikaza);
       ps.setString(6, String.valueOf(pogon));
       ps.setDouble(7, snagaMotora);
       ps.setString(8, String.valueOf(gorivo));
       
       
    }

    @Override
    public String getUpdateQuery() {
       return "UPDATE vozilo SET marka=?,model=?,godinaProizvodnje=?,cena=?,kubikaza=?,pogon=?,snagaMotora=?,gorivo=? WHERE idVozilo=? ";
              
    }

    @Override
    public void fillUpdateStatement(PreparedStatement ps) throws SQLException {
        ps.setString(1, marka);
       ps.setString(2, model);
       ps.setInt(3, godinaProizvodnje); // ps.setInt(3, godinaProizvodnje.getValue());
       ps.setDouble(4, cena);
       ps.setDouble(5, kubikaza);
       ps.setString(6, String.valueOf(pogon));
       ps.setDouble(7, snagaMotora);
       ps.setString(8, String.valueOf(gorivo));
       ps.setInt(9, idVozilo);
    }

    @Override
    public String getDeleteQuery() {
        return "DELETE FROM vozilo WHERE idVozilo=?";
    }

    @Override
    public void fillDeleteStatement(PreparedStatement ps) throws SQLException {
       ps.setInt(1, idVozilo);
    }

    @Override
    public String getSelectQuery() {
        return "SELECT * FROM vozilo WHERE idVozilo=?";
    }

    @Override
    public void fillSelectStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, idVozilo);
    }

    @Override
    public Vozilo createFromResultSet(ResultSet rs) throws SQLException {
        return new Vozilo(
        rs.getInt("idVozilo"),
        rs.getString("marka"),
        rs.getString("model"),
        rs.getInt("godinaProizvodnje"),
        rs.getDouble("cena"),
        rs.getDouble("kubikaza"),
        VrstaPogona.valueOf(rs.getString("pogon").toUpperCase()),
        rs.getDouble("snagaMotora"),
        VrstaGoriva.valueOf(rs.getString("gorivo").toUpperCase())
        );
    }

    @Override
    public String getSelectAllQuery() {
         return "SELECT * FROM vozilo";
    }

    @Override
    public void fillSelectAllStatement(PreparedStatement ps) throws SQLException {
        //
    }

    @Override
    public List<Vozilo> createListFromResultSet(ResultSet rs) throws SQLException {
        List<Vozilo> lista = new ArrayList<>();
        
        while(rs.next()){
           lista.add(new Vozilo(
        rs.getInt("idVozilo"),
        rs.getString("marka"),
        rs.getString("model"),
        //Year.of(rs.getInt("godinaProizvodnje")),
        rs.getInt("godinaProizvodnje"),
        rs.getDouble("cena"),
        rs.getDouble("kubikaza"),
        VrstaPogona.valueOf(rs.getString("pogon").toUpperCase()),
        rs.getDouble("snagaMotora"),
        VrstaGoriva.valueOf(rs.getString("gorivo").toUpperCase())
        ));
        }
        return lista;
    }
    
}
