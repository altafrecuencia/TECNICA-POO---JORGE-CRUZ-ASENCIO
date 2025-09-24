package Principal;
import Vista.Formulario1;

public class Main {
    public static Formulario1 f1;
    
    public static void main(String[] args) {
      f1 = new Formulario1();
      f1.setTitle("Relacion de Dependencia");
      f1.setLocationRelativeTo(null);
      f1.setVisible(true);
    }
    
}
