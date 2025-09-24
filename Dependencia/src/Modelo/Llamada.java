package Modelo;

public class Llamada {
    private String tipo;
    private int min;
    private String horario;
    private static int conta=0;
    //contructor
    public Llamada(){
        conta++;
    }
    //gett y sett
    public String getTipo() {return tipo;}
    public void setTipo(String tipo) {this.tipo = tipo;}
    public int getMin() {return min;  }
    public void setMin(int min) {   this.min = min;  }
    public String getHorario() {return horario; }
    public void setHorario(String horario) {this.horario = horario; }
    public static int getConta() {return conta;}
    public static void setConta(int conta) { Llamada.conta = conta; }
    
    //metodo para el costo por minuto
    public double CostoMinuto(){
        switch(tipo){
            case "FIJO":
                if(horario.equals("MAÑANA")) return 0.20;
                if(horario.equals("TARDE")) return 0.20;
                if(horario.equals("NOCHE")) return 0.15;
                if(horario.equals("MADRUGADA")) return 0.15;
            case "CELULAR":
                if(horario.equals("MAÑANA")) return 0.50;
                if(horario.equals("TARDE")) return 0.50;
                if(horario.equals("NOCHE")) return 0.35;
                if(horario.equals("MADRUGADA")) return 0.35;
        }
        return 0;
    }
    public double costLlamada(){
        return min * CostoMinuto();
    }
}
