/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package transfer;

import java.io.Serializable;

/**
 *
 * @author Proba
 */
public class KlijentskiZahtev implements Serializable {
    private int operacija;
    private Object param;

    public KlijentskiZahtev() {
    }

    
    public KlijentskiZahtev(int Operacija, Object param) {
        this.operacija = Operacija;
        this.param = param;
    }

    public int getOperacija() {
        return operacija;
    }

    public void setOperacija(int Operacija) {
        this.operacija = Operacija;
    }

    public Object getParam() {
        return param;
    }

    public void setParam(Object param) {
        this.param = param;
    }
    
    
    
}
