package Modelo;
//librerias
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;

public class Impresion {
    //metodo imprimir una llamada en el JTextArea
    public void mostrarTextArea(JTextArea txa, Llamada reg){
        txa.append("\n**************************"+
                   "\nNro. Registro     : "+ Llamada.getConta()+
                   "\nTipo Llamada      : "+ reg.getTipo()+
                   "\nMinutos Llamada   : "+ reg.getMin()+
                   "\nHorario Llamada   : "+ reg.getHorario()+
                   "\nCosto por Minuto  : "+ reg.CostoMinuto()+
                   "\nCosto de Llamada  : "+ reg.costLlamada());
    }
    //metodo imprimir la llamada en una tabla
    public void mostrarTabla(DefaultTableModel modelo, Llamada reg){
        Object[] fila = {Llamada.getConta(),reg.getTipo(),reg.getMin(),
                        reg.getHorario(),reg.CostoMinuto(),reg.costLlamada()};
        modelo.addRow(fila);
    }
}
