import java.util.Scanner;
public class Sistema_Habitos_saludables {
    public static void main(String[] args) {
        double metaAgua, metaSueno, metaAct, agua, sueno, actividad, totalAgua, totalSueno, totalAct, promSueno, porcentaje;
        int cumpleAgua, cumpleSueno, cumpleAct, cumpleTodas, totalCumplidas, dia;
        totalAgua = 0;
        totalSueno = 0;
        totalAct = 0;
        cumpleAgua = 0;
        cumpleSueno = 0;
        cumpleAct = 0;
        cumpleTodas = 0;
        Scanner tcl = new Scanner(System.in);
        System.out.print("Ingrese la meta diaria de agua en litros: ");
        metaAgua = tcl.nextDouble();
        while (metaAgua < 0) {
            System.out.print("Ingrese una cantidad positiva: ");
            metaAgua = tcl.nextDouble();
        }
        System.out.print("Ingrese la meta diaria de sueño en horas: ");
        metaSueno = tcl.nextDouble();
        while (metaSueno < 0 || metaSueno > 24) {
            System.out.print("Ingrese entre 0 y 24 horas: ");
            metaSueno = tcl.nextDouble();
        }
        System.out.print("Ingrese la meta diaria de actividad fisica en minutos: ");
        metaAct = tcl.nextDouble();
        while (metaAct < 0 || metaAct > 1440) {
            System.out.print("Valor no valido, ingrese entre 0 y 1440 min: ");
            metaAct = tcl.nextDouble();
        }
        for (dia = 1; dia <= 7; dia++) {
            System.out.println("Dia " + dia + ":");
            System.out.print("Ingrese el consumo de agua en litros: ");
            agua = tcl.nextDouble();
            while (agua < 0) {
                System.out.print("No se permiten cantidadades negativas,vuelva a intentar: ");
                agua = tcl.nextDouble();
            }
            System.out.print("Ingrese las horas de sueño: ");
            sueno = tcl.nextDouble();
            while (sueno < 0 || sueno > 24) {
                System.out.print("ERROR, ingrese entre 0 y 24 horas: ");
                sueno = tcl.nextDouble();
            }
            System.out.print("Ingrese los minutos de actividad fisica realizada: ");
            actividad = tcl.nextDouble();
            while (actividad < 0 || actividad > 1440) {
                System.out.print("ERROR, ingrese entre 0 y 1440 minutos: ");
                actividad = tcl.nextDouble();
            }
            totalAgua += agua;
            totalSueno += sueno;
            totalAct += actividad;
            if (agua >= metaAgua) 
                cumpleAgua++;
            if (sueno >= metaSueno) 
                cumpleSueno++;
            if (actividad >= metaAct) 
                cumpleAct++;
            if (agua >= metaAgua && sueno >= metaSueno && actividad >= metaAct)
                cumpleTodas++;
        }
        promSueno = totalSueno / 7;
        totalCumplidas = cumpleAgua + cumpleSueno + cumpleAct;
        porcentaje = (totalCumplidas / 21.0) * 100;
        System.out.println("Resumen Semanal");
        System.out.println("El total de agua consumida es: " + totalAgua + " litros");
        System.out.printf("El promedio diario de sueño es: %.2f horas%n", promSueno);
        System.out.println("El total de actividad fisica es: " + totalAct + " minutos");
        System.out.println("Los dias en que cumplio la meta de hidratacion es: " + cumpleAgua + " dias");
        System.out.println("Los dias en que cumplio la meta de descanso es: " + cumpleSueno + " dias");
        System.out.println("Los dias en que cumplio la meta de actividad fisica es: " + cumpleAct + " dias");
        System.out.println("Los dias en que cumplio las tres metas es: " + cumpleTodas + " dias");
        System.out.printf("El porcentaje general del cumplimiento de sus actividades es: %.2f%n", porcentaje);
    }
}
/***
* EVIDENCIA DEL RUN:
run:
Ingrese la meta diaria de agua en litros: 4
Ingrese la meta diaria de sueño en horas: 8
Ingrese la meta diaria de actividad fisica en minutos: 30
Dia 1:
Ingrese el consumo de agua en litros: 3
Ingrese las horas de sueño: 7
Ingrese los minutos de actividad fisica realizada: 20
Dia 2:
Ingrese el consumo de agua en litros: 4
Ingrese las horas de sueño: 8
Ingrese los minutos de actividad fisica realizada: 35
Dia 3:
Ingrese el consumo de agua en litros: 2
Ingrese las horas de sueño: 6
Ingrese los minutos de actividad fisica realizada: 30
Dia 4:
Ingrese el consumo de agua en litros: 5
Ingrese las horas de sueño: 9
Ingrese los minutos de actividad fisica realizada: 45
Dia 5:
Ingrese el consumo de agua en litros: 4
Ingrese las horas de sueño: 8
Ingrese los minutos de actividad fisica realizada: 60
Dia 6:
Ingrese el consumo de agua en litros: 2
Ingrese las horas de sueño: 5
Ingrese los minutos de actividad fisica realizada: 8
Dia 7:
Ingrese el consumo de agua en litros: 3
Ingrese las horas de sueño: 8
Ingrese los minutos de actividad fisica realizada: 90
Resumen Semanal
El total de agua consumida es: 23.0 litros
El promedio diario de sueño es: 7,29 horas
El total de actividad fisica es: 288.0 minutos
Los dias en que cumplio la meta de hidratacion es: 3 dias
Los dias en que cumplio la meta de descanso es: 4 dias
Los dias en que cumplio la meta de actividad fisica es: 5 dias
Los dias en que cumplio las tres metas es: 3 dias
El porcentaje general del cumplimiento de sus actividades es: 57,14
BUILD SUCCESSFUL (total time: 2 minutes 58 seconds)
 */