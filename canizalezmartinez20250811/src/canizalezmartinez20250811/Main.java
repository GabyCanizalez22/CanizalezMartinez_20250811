/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package canizalezmartinez20250811;

/**
 *
 * @author UFG
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    
    //variables globales 
    public static int horasenundia = 24;
    public static int segundosenunahora = 3600;
    public static int segundosenunminuto = 60;
    
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        //variable local 
        int segundostotales = 91111;
        
        //se asigna el valor de dias a la variable local
        int  dias = calculardias(segundostotales);
       
        //se asigna el valor de los segundos excedentes o restantes despues del calculo de dias
        //calculando los dias
        int segundosrestantesdespuesdeextraerdias = obtenersegundosrestantesdespuesdeextraerdias(segundostotales);
        
        //se asigna el valor de las horas a partir de los segundos execdentes del calculo dias
         int horas = calcularhoras( segundosrestantesdespuesdeextraerdias);
         
        //se asigna el valor de las segundos  a partir de los segundos execdentes del calculo dias
         int segundosrestantesdespuesdeextraerhoras = obtenersegundosrestantesdespuesdeextraerhoras(segundosrestantesdespuesdeextraerdias);
         
        //se asigna el valor de las minutos  a partir de los segundos execdentes del calculo horas
         int minutos = calcularminutos(segundosrestantesdespuesdeextraerhoras);
         
         //los segundos quedan despues de haber realizado todos los calculos anteriores
         int segundosfinales = obtenersegundosrestantesdespuesdeextraerhoras(segundosrestantesdespuesdeextraerhoras);
         
         //salida del usuario
        System.out.println(" usted ha solicitado calcular horas, minutos y segundos a partir de un numero mayor a 86400");
        System.out.println("usted ha indicado el valor actual de segundos como " +segundostotales);
        System.out.println("dias" +dias);
        System.out.println("horas " +horas);
        System.out.println("minutos" +minutos);
        System.out.println("segundos" +segundosfinales);
    }
    
    //calcular la cantidad de dias
        public static int calculardias(int segundostotales){
            return segundostotales/(Main.horasenundia * Main.segundosenunahora);
                
            }
        
        //modulo para calcular los segundos restantes despues de extraer los dias
public static int obtenersegundosrestantesdespuesdeextraerdias (int segundostotales){
    return segundostotales % (Main.horasenundia * Main.segundosenunahora);
   
}

//modulo para calcula horas
public static int calcularhoras (int segundosrestantes){
    return segundosrestantes / Main.segundosenunahora;
}

//modulo para calcular los segundos restantes despues de extraer las horas
public static int obtenersegundosrestantesdespuesdeextraerhoras(int segundosrestantes){
    return segundosrestantes % Main.segundosenunahora;
}

//moudlo para calcular la cantidad de minutos a partir de los segundos restantes
public static int calcularminutos (int segundosrestantes){
    return segundosrestantes / Main.segundosenunminuto;
}


//modulo para calcular los segundos restantes de toda la operacion
public static int obtenersegundosrestantesdespuesdeextraerminutos(int segundosrestantes){
    return segundosrestantes % Main.segundosenunminuto;
}
        }

    
    
