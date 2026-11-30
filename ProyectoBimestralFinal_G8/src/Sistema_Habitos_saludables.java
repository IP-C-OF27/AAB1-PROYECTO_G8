import java.util.Scanner;
public class Sistema_Habitos_saludables {
    public static void main(String[] args) {
        double metaAgua, metaSueno, metaAct, agua, sueno, actividad, totalAgua, totalSueno, totalAct, promSueno, porcentaje;
        int cumpleAgua, cumpleSueno, cumpleAct, cumpleTodas, totalCumplidas, dia;
        totalAgua=0;
        totalSueno=0;
        totalAct=0;
        cumpleAgua=0;
        cumpleSueno=0;
        cumpleAct=0;
        cumpleTodas=0;
        Scanner tcl = new Scanner(System.in);
        System.out.print("Ingrese la meta diaria de agua en litros: ");
        metaAgua=tcl.nextDouble();
        while (metaAgua<0){
            System.out.print("Ingrese una cantidad positiva: ");
            metaAgua=tcl.nextDouble();
        }
        System.out.print("Ingrese la meta diaria de sueño en horas: ");
        metaSueno=tcl.nextDouble();
        while (metaSueno<0 || metaSueno>24){
            System.out.print("Ingrese entre 0 y 24 horas: ");
            metaSueno=tcl.nextDouble();
        }
        System.out.print("Ingrese la meta diaria de actividad fisica en minutos: ");
        metaAct=tcl.nextDouble();
        while (metaAct<0 || metaAct>1440){
            System.out.print("Valor no valido, ingrese entre 0 y 1440 min: ");
            metaAct=tcl.nextDouble();
        }
        for (dia=1; dia<=7; dia++){
            System.out.println("Dia " + dia + ":" );
            System.out.print("Ingrese el consumo de agua en litros: ");
            agua=tcl.nextDouble();
            while (agua<0){
                System.out.print("No se permiten cantidadades negativas,vuelva a intentar: ");
                agua=tcl.nextDouble();
            }
            System.out.print("Ingrese las horas de sueño: ");
            sueno=tcl.nextDouble();
            while (sueno<0 || sueno>24){
                System.out.print("ERROR, ingrese entre 0 y 24 horas: ");
                sueno=tcl.nextDouble();
            }
            System.out.print("Ingrese los minutos de actividad fisica realizada: ");
            actividad=tcl.nextDouble();
            while (actividad<0 || actividad>1440){
                System.out.print("ERROR, ingrese entre 0 y 1440 minutos: ");
                actividad=tcl.nextDouble();
            }
            
        }
            
        
    }
    
}