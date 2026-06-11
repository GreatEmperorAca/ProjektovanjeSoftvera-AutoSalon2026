/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;
import domen.DomainObject;
import java.sql.*;
import java.util.List;
import java.util.TimeZone;
import model.FizickoLice;
import model.Kupac;
import model.PravnoLice;
import model.ProdEvidencija;
import model.Racun;
/**
 *
 * @author Proba
 */
public class DBBroker {
     // --- DEFAULT CRUD metode ---
    public <T extends DomainObject<T>> Object insert(T obj) throws SQLException {
        try (PreparedStatement ps = Konekcija.getInstance().getKonekcija()
                .prepareStatement(obj.getInsertQuery(), Statement.RETURN_GENERATED_KEYS)) {

            obj.fillInsertStatement(ps);
            //int affectedRows = ps.executeUpdate();
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                System.out.println(rs.getInt(1));
                        return rs.getInt(1); // auto-inkrement primary key
                    }

            /*if (obj instanceof Racun) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1); // auto-inkrement primary key
                    }
                }
            }
            if (obj instanceof Kupac || obj instanceof PravnoLice || obj instanceof FizickoLice) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1); // auto-inkrement primary key
                    }
                }
            }*/

           return null; 
            
        }
    }
    
     public <T extends DomainObject<T>> Object insertBool(T obj) throws SQLException {
        try (PreparedStatement ps = Konekcija.getInstance().getKonekcija()
                .prepareStatement(obj.getInsertQuery())) {

            obj.fillInsertStatement(ps);
            int affectedRows = ps.executeUpdate();
           
            return affectedRows > 0; 
            
        }
    }

    public <T extends DomainObject<T>> Object update(T obj) throws SQLException {
        try (PreparedStatement ps = Konekcija.getInstance().getKonekcija()
                .prepareStatement(obj.getUpdateQuery())) {
            obj.fillUpdateStatement(ps);
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        }
    }

    public <T extends DomainObject<T>> Object delete(T obj) throws SQLException {
       /*if(obj instanceof ProdEvidencija){
           System.out.println("id1"+((ProdEvidencija) obj).getProdavac().getIdProdavac());
            System.out.println(((ProdEvidencija) obj).getProdavnica().getIdProdavnica());
           System.out.println(((ProdEvidencija)obj).getDatum());
           System.out.println(((ProdEvidencija)obj).getDatum().getClass());
           System.out.println(TimeZone.getDefault());
       }*/
        try (PreparedStatement ps = Konekcija.getInstance().getKonekcija()
                .prepareStatement(obj.getDeleteQuery())) {
            
            obj.fillDeleteStatement(ps);
            System.out.println(ps);
            int affectedRows = ps.executeUpdate();
            System.out.println(affectedRows);
            return affectedRows > 0;
        }
    }

    public <T extends DomainObject> T select(T obj) throws SQLException {
        try (PreparedStatement ps = Konekcija.getInstance().getKonekcija()
                .prepareStatement(obj.getSelectQuery())) {
            obj.fillSelectStatement(ps);
            System.out.println(ps);
            try (ResultSet rs = ps.executeQuery()) {
                return (T) obj.createFromResultSet(rs);
            }
        }
    }

    public <T extends DomainObject> List<T> selectAll(T obj) throws SQLException {
        try (PreparedStatement ps = Konekcija.getInstance().getKonekcija()
                .prepareStatement(obj.getSelectAllQuery())) {
            obj.fillSelectAllStatement(ps);
            try (ResultSet rs = ps.executeQuery()) {
                return (List<T>) obj.createListFromResultSet(rs);
            }
        }
    }

    /* public FizickoLice selectKupacFizickoLice(Kupac k) throws SQLException {
        FizickoLice fl = new FizickoLice();
        fl.setIdKupac(k.getIdKupac());
        try (PreparedStatement ps = Konekcija.getInstance().getKonekcija()
                .prepareStatement(fl.getSelectQuery())) {
            fl.fillSelectStatement(ps);
            try (ResultSet rs = ps.executeQuery()) {
                return fl.createFromResultSet(rs);
            }
        }

    }

    public PravnoLice selectKupacPravnoLice(Kupac k) throws SQLException {
        PravnoLice pl = new PravnoLice();
        pl.setIdKupac(k.getIdKupac());
        try (PreparedStatement ps = Konekcija.getInstance().getKonekcija()
                .prepareStatement(pl.getSelectQuery())) {
            pl.fillSelectStatement(ps);
            try (ResultSet rs = ps.executeQuery()) {
                return pl.createFromResultSet(rs);
            }
        }
    }*/
}
