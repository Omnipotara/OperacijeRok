/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Izraz;
import org.w3c.dom.views.AbstractView;

/**
 *
 * @author Omnix
 */
public class ModelTabeleIzraza extends AbstractTableModel{
    List<Izraz> listaIzraza = new ArrayList<>();
    String[] kolone = {"Operand 1", "Operacija", "Operand 2", "Rezultat"};
    
    public ModelTabeleIzraza(List<Izraz> listaIzraza){
        this.listaIzraza = listaIzraza;
    }

    @Override
    public int getRowCount() {
        return listaIzraza.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Izraz i = listaIzraza.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return i.getOperand1();
            case 1:
                return i.getOperacija();
            case 2:
                return i.getOperand2();
            case 3:
                return i.getRezultat();
            default:
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    
    
}
