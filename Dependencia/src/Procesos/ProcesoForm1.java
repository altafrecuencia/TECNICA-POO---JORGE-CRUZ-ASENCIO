package Procesos;
//librerias
import Vista.Formulario1;
import Modelo.*;

public class ProcesoForm1 {
    public static void limpiarEntradas(Formulario1 f1){
        f1.cbxHorario.setSelectedIndex(0);
        f1.cbxTipoLla.setSelectedIndex(0);
        f1.spnMinutos.setValue(0);
        f1.cbxHorario.requestFocus();
    }
    public static Llamada leerRegistro(Formulario1 f1){
        //crea el objeto Llamada
        Llamada lla = new Llamada();
        lla.setTipo(f1.cbxTipoLla.getSelectedItem().toString());
        lla.setMin(Integer.parseInt(f1.spnMinutos.getValue().toString()));
        lla.setHorario(f1.cbxHorario.getSelectedItem().toString());
        return lla;
    }
}
