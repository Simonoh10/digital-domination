/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab_final_mbo_she_alm;

import java.util.Random;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author simonhoyos
 */
public class Lab_Final_MBO_SHE_ALM {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int op=0;
        
        while(op!=3){
            String menu=
                    
                    "*******************************************************************\n"
                    + "                         BIENVENIDOS      \n"
                    +"*******************************************************************\n"
                    +"1. Miscelanea de juegos\n"
                    +"2. Procesos Matematicos\n"
                    +"3. Salir\n"
                    +"\nSeleccione una opcion: ";
            op =Integer.parseInt(JOptionPane.showInputDialog(menu)) ;
         switch(op){
             case 1:
                 int opMisc=0;
                 String misc=
                    
                    "*******************************************************************\n"
                    + "                      JUEGOS DISPONIBLES   \n"
                    +"*******************************************************************\n"
                    +"1. Conteniendo Virus\n"
                    +"2. Punto y fama para el hacking etico\n"
                    +"3. La Margarita\n"
                    + "4. Volver a menú\n"
                    +"\nSeleccione una opcion: ";
                    opMisc =Integer.parseInt(JOptionPane.showInputDialog(misc)) ;
                    if(opMisc!=1 && opMisc!=2 && opMisc!=3 && opMisc!=4){
                        String m=
                            "*******************************************************************\n"
                            + "                    INGRESE UNA OPCIÓN   \n"
                            + "                          VALIDA   "
                           
                            +"*******************************************************************\n";
                    JOptionPane.showMessageDialog(null, m);
                    op=1;
                    }
                    switch(opMisc){
                        case 1:
                            String bien=
                             "*******************************************************************\n"
                           + "                            BIENVENIDO                                \n"
                            +"                       A CONTENIENDO VIRUS   \n"
                           
                            +"*******************************************************************\n";
                         JOptionPane.showMessageDialog(null, bien);
                         String reglas=
                             "*******************************************************************\n"
                           + "                       REGLAS DEL JUEGO   \n"
                             +"*******************************************************************\n"
                            +"1.Cada jugador empieza con una cantidad de virus que debe neutralizar.\n"
                            +"2.En tu turno, lanza un dado para saber en qué servidor (1 a 6) debes\n colocar un virus.\n"
                            +"3.Los servidores del 1 al 5 tienen capacidad limitada (igual a su número).\n"
                            +"4.Si el servidor tiene espacio, colocas un virus allí y sigues jugando.\n"
                            +"5.Si el servidor está lleno, colapsa, se limpia y recuperas esos virus,\n perdiendo el turno\n"
                            +"6.El servidor 6 nunca colapsa y acepta todos los virus que quieras.\n"
                            +"7.El objetivo es quedarte sin virus antes de que los servidores colapsen\n demasiado.\n"
                            ;
                         
                         JOptionPane.showMessageDialog(null, reglas);
                         String dificultad=
                             "*******************************************************************\n"
                           + "                       DIFICULTAD   \n"
                            +"*******************************************************************\n"
                             +"1. FACIL(3 virus)\n"
                             +"2. MEDIO(5 virus)\n"
                             +"3. DIFICIL(8 virus)\n"
                             +"\nSELECCIONE UNA OPCION:";
                         int opDif=Integer.parseInt(JOptionPane.showInputDialog(dificultad));
                         String numJug=
                             "*******************************************************************\n"
                           + "                    NUMERO DE JUGADORES   \n"
                            +"            (ingrese el numero de jugadores 1-4)\n"
                            +"*******************************************************************\n";
                          int jug=Integer.parseInt(JOptionPane.showInputDialog(numJug));
                         switch(opDif){
                             case 1:
                               if(jug==1){
                                   Random random = new Random();

                                    
                                    int s1 = 0;
                                    int s2 = 0;
                                    int s3 = 0;
                                    int s4 = 0;
                                    int s5 = 0;
                                    int s6 = 0; 

                                    
                                    int cap1 = 1;
                                    int cap2 = 2;
                                    int cap3 = 3;
                                    int cap4 = 4;
                                    int cap5 = 5;
                                    


                                    int virusJugador = 3;


                                    boolean salir = false;

                                    while (!salir && virusJugador > 0) {

                                        
                                        String estado = "Estado actual:\n"
                                                + "Virus restantes del jugador: " + virusJugador + "\n\n"
                                                + "Servidor 1 [" + s1 + "/" + cap1 + "]\n"
                                                + "Servidor 2 [" + s2 + "/" + cap2 + "]\n"
                                                + "Servidor 3 [" + s3 + "/" + cap3 + "]\n"
                                                + "Servidor 4 [" + s4 + "/" + cap4 + "]\n"
                                                + "Servidor 5 [" + s5 + "/" + cap5 + "]\n"
                                                + "Servidor 6 [" + s6 + "/∞]\n\n"
                                                + "Se lanzará el dado...";
                                        JOptionPane.showMessageDialog(null, estado);

                                        int dado = random.nextInt(6) + 1; // 1..6
                                        JOptionPane.showMessageDialog(null, "Salió el número: " + dado);

                                        if (dado == 6) {
                                            
                                            if (virusJugador > 0) {
                                                s6=s6+1;
                                                virusJugador=virusJugador-1;
                                                JOptionPane.showMessageDialog(null,
                                                        "Colocas un virus en el servidor 6.\n"
                                                      + "Servidor 6 ahora tiene " + s6 + " virus.\n"
                                                      + "Te quedan " + virusJugador + " virus por neutralizar.");
                                            }
                                        } else {
                                            // Servidores 1..5
                                            switch (dado) {
                                                case 1:
                                                    if (s1 >= cap1) {
                                                        int liberados = s1;
                                                        s1 = 0;
                                                        virusJugador += liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 1 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                        s1=s1+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 1.\n"
                                                              + "Servidor 1: " + s1 + "/" + cap1 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;

                                                case 2:
                                                    if (s2 >= cap2) {
                                                        int liberados = s2;
                                                        s2 = 0;
                                                        virusJugador= virusJugador+ liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 2 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                        s2=s2+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 2.\n"
                                                              + "Servidor 2: " + s2 + "/" + cap2 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;

                                                case 3:
                                                    if (s3 >= cap3) {
                                                        int liberados = s3;
                                                        s3 = 0;
                                                        virusJugador += liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 3 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                         s3=s3+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 3.\n"
                                                              + "Servidor 3: " + s3 + "/" + cap3 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;

                                                case 4:
                                                    if (s4 >= cap4) {
                                                        int liberados = s4;
                                                        s4 = 0;
                                                        virusJugador += liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 4 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                         s4=s4+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 4.\n"
                                                              + "Servidor 4: " + s4 + "/" + cap4 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;

                                                case 5:
                                                    if (s5 >= cap5) {
                                                        int liberados = s5;
                                                        s5 = 0;
                                                        virusJugador += liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 5 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                         s5=s5+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 5.\n"
                                                              + "Servidor 5: " + s5 + "/" + cap5 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;
                                            }
                                        }

                                        
                                        
                                    }

                                    if (virusJugador == 0) {
                                        JOptionPane.showMessageDialog(null,
                                                "¡Has neutralizado todos tus virus!\nFin del juego.");
                                    } else {
                                        JOptionPane.showMessageDialog(null,
                                                "Has salido del juego con " + virusJugador + " virus restantes.");
                                    }

                                }else if(jug>1 && jug<=4){
                                  String j1 = "", j2 = "", j3 = "", j4 = "";

                                    
                                    int v1 = 0, v2 = 0, v3 = 0, v4 = 0;

                                    
                                    int s1 = 0, s2 = 0, s3 = 0, s4 = 0, s5 = 0, s6 = 0;
                                    int cap1 = 1, cap2 = 2, cap3 = 3, cap4 = 4, cap5 = 5;
                                    int turno = 1;
                                    boolean ganador = false;
                                    Random random = new Random();
                                    j1 = JOptionPane.showInputDialog("Nombre del Jugador 1:");
                                    j2 = JOptionPane.showInputDialog("Nombre del Jugador 2:");
                                    if (jug >= 3){
                                        j3 = JOptionPane.showInputDialog("Nombre del Jugador 3:");
                                    }
                                    if (jug == 4){
                                        j4 = JOptionPane.showInputDialog("Nombre del Jugador 4:");
                                    }

                                    
                                    if (j1.equals("")){
                                        j1 = "Jugador 1";
                                    }
                                    if (j2.equals("")){
                                        j2 = "Jugador 2";
                                    }
                                    if (jug >= 3 && j3.equals("")){
                                        j3 = "Jugador 3";
                                    }
                                    if (jug == 4 && j4.equals("")){
                                        j4 = "Jugador 4";
                                    }

                                    
                                    v1 = 3;
                                    v2 = 3;
                                    if (jug >= 3){
                                        v3 = 3;
                                    }
                                    if (jug == 4){
                                        v4 = 3;
                                    }


                                    
                                    while (!ganador) {

                                        String nombre = "";
                                        int virus = 0;

                                        if (turno == 1) {
                                            nombre = j1;
                                            virus = v1; 
                                        }
                                        else if (turno == 2) {
                                            nombre = j2;
                                            virus = v2;
                                        }
                                        else if (turno == 3) {
                                            nombre = j3;
                                            virus = v3;
                                        }
                                        else if (turno == 4) {
                                            nombre = j4;
                                            virus = v4; 
                                        }

                                        if (virus == 0) {
                                            JOptionPane.showMessageDialog(null, nombre + " ha neutralizado todos sus virus y gana!!!!!");
                                            ganador = true;
                                            break;
                                        }

                                        JOptionPane.showMessageDialog(null,
                                            "Turno de: " + nombre + "\n\n" +
                                            j1 + ": " + v1 + " virus\n" +
                                            j2 + ": " + v2 + " virus\n" +
                                            (jug >= 3 ? j3 + ": " + v3 + " virus\n" : "") +
                                            (jug == 4 ? j4 + ": " + v4 + " virus\n" : "") +
                                            "\nServidores:\n" +
                                            "S1 [" + s1 + "/" + cap1 + "]\n" +
                                            "S2 [" + s2 + "/" + cap2 + "]\n" +
                                            "S3 [" + s3 + "/" + cap3 + "]\n" +
                                            "S4 [" + s4 + "/" + cap4 + "]\n" +
                                            "S5 [" + s5 + "/" + cap5 + "]\n" +
                                            "S6 [" + s6 + "/∞]\n"
                                        );

                                        int dado = random.nextInt(6) + 1;
                                        JOptionPane.showMessageDialog(null, nombre + " lanza el dado y sale: " + dado);

                                        int servidor = dado;
                                        int capacidad = servidor;
                                        int actual = 0;

                                        
                                        if (dado == 6) {
                                            s6=s6+1;
                                            virus=virus-1;

                                            if (turno == 1){
                                                v1 = virus;
                                            }
                                            if (turno == 2){
                                                v2 = virus;
                                            }
                                            if (turno == 3){
                                                v3 = virus;
                                            }
                                            if (turno == 4){
                                                v4 = virus;
                                            }

                                            if (virus == 0) {
                                                JOptionPane.showMessageDialog(null, "¡" + nombre + " ganó!");

                                                ganador = true;
                                            }

                                        } else {

                                            
                                            if (servidor == 1){
                                                actual = s1;
                                            }
                                            else if (servidor == 2){
                                                actual = s2;
                                            }
                                            else if (servidor == 3){
                                                actual = s3;
                                            }
                                            else if (servidor == 4){
                                                actual = s4;
                                            }
                                            else if (servidor == 5){
                                                actual = s5;
                                            }

                                            
                                            if (actual >= capacidad) {
                                                virus += actual;

                                                if (servidor == 1){
                                                    s1 = 0;
                                                }
                                                else if (servidor == 2){
                                                    s2 = 0;
                                                }
                                                else if (servidor == 3){
                                                    s3 = 0;
                                                }
                                                else if (servidor == 4){
                                                    s4 = 0;
                                                }
                                                else if (servidor == 5){
                                                    s5 = 0;
                                                }

                                                JOptionPane.showMessageDialog(null,
                                                    "¡Servidor " + servidor + " colapsó!\n" +
                                                    "Recuperas " + actual + " virus.\n" +
                                                    "Pierdes el turno."
                                                );

                                            } else {
                                                actual=actual+1;
                                                virus=virus-1;

                                                if (servidor == 1){
                                                    s1 = actual;
                                                }
                                                else if (servidor == 2){
                                                    s2 = actual;
                                                }
                                                else if (servidor == 3){
                                                    s3 = actual;
                                                }
                                                else if (servidor == 4){
                                                    s4 = actual;
                                                }
                                                else if (servidor == 5){
                                                    s5 = actual;
                                                }

                                                if (virus == 0) {
                                                    JOptionPane.showMessageDialog(null, "¡" + nombre + " ganó!");
                                                    ganador = true;
                                                }
                                            }

                                            
                                            if (turno == 1){
                                                v1 = virus;
                                            }
                                            else if (turno == 2){
                                                v2 = virus;
                                            }
                                            else if (turno == 3){
                                                v3 = virus;
                                            }
                                            else if (turno == 4){
                                                v4 = virus;
                                            }
                                        }

                                        
                                        turno=turno+1;
                                        if (turno > jug){
                                            turno = 1;
                                        }
                                    }  
                                    
                                                
                                            
                                        
                                    
            
                                            
                                        
                                }
                                   break;
                             case 2:
                                   if(jug==1){
                                   Random random = new Random();

                                    
                                    int s1 = 0;
                                    int s2 = 0;
                                    int s3 = 0;
                                    int s4 = 0;
                                    int s5 = 0;
                                    int s6 = 0; 

                                    
                                    int cap1 = 1;
                                    int cap2 = 2;
                                    int cap3 = 3;
                                    int cap4 = 4;
                                    int cap5 = 5;
                                    


                                    int virusJugador = 5;


                                    boolean salir = false;

                                    while (!salir && virusJugador > 0) {

                                        
                                        String estado = "Estado actual:\n"
                                                + "Virus restantes del jugador: " + virusJugador + "\n\n"
                                                + "Servidor 1 [" + s1 + "/" + cap1 + "]\n"
                                                + "Servidor 2 [" + s2 + "/" + cap2 + "]\n"
                                                + "Servidor 3 [" + s3 + "/" + cap3 + "]\n"
                                                + "Servidor 4 [" + s4 + "/" + cap4 + "]\n"
                                                + "Servidor 5 [" + s5 + "/" + cap5 + "]\n"
                                                + "Servidor 6 [" + s6 + "/∞]\n\n"
                                                + "Se lanzará el dado...";
                                        JOptionPane.showMessageDialog(null, estado);

                                        int dado = random.nextInt(6) + 1; // 1..6
                                        JOptionPane.showMessageDialog(null, "Salió el número: " + dado);

                                        if (dado == 6) {
                                            
                                            if (virusJugador > 0) {
                                                s6=s6+1;
                                                virusJugador=virusJugador-1;
                                                JOptionPane.showMessageDialog(null,
                                                        "Colocas un virus en el servidor 6.\n"
                                                      + "Servidor 6 ahora tiene " + s6 + " virus.\n"
                                                      + "Te quedan " + virusJugador + " virus por neutralizar.");
                                            }
                                        } else {
                                            // Servidores 1..5
                                            switch (dado) {
                                                case 1:
                                                    if (s1 >= cap1) {
                                                        int liberados = s1;
                                                        s1 = 0;
                                                        virusJugador += liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 1 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                        s1=s1+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 1.\n"
                                                              + "Servidor 1: " + s1 + "/" + cap1 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;

                                                case 2:
                                                    if (s2 >= cap2) {
                                                        int liberados = s2;
                                                        s2 = 0;
                                                        virusJugador= virusJugador+ liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 2 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                        s2=s2+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 2.\n"
                                                              + "Servidor 2: " + s2 + "/" + cap2 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;

                                                case 3:
                                                    if (s3 >= cap3) {
                                                        int liberados = s3;
                                                        s3 = 0;
                                                        virusJugador += liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 3 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                         s3=s3+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 3.\n"
                                                              + "Servidor 3: " + s3 + "/" + cap3 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;

                                                case 4:
                                                    if (s4 >= cap4) {
                                                        int liberados = s4;
                                                        s4 = 0;
                                                        virusJugador += liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 4 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                         s4=s4+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 4.\n"
                                                              + "Servidor 4: " + s4 + "/" + cap4 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;

                                                case 5:
                                                    if (s5 >= cap5) {
                                                        int liberados = s5;
                                                        s5 = 0;
                                                        virusJugador += liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 5 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                         s5=s5+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 5.\n"
                                                              + "Servidor 5: " + s5 + "/" + cap5 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;
                                            }
                                        }

                                        
                                        
                                    }

                                    if (virusJugador == 0) {
                                        JOptionPane.showMessageDialog(null,
                                                "¡Has neutralizado todos tus virus!\nFin del juego.");
                                    } else {
                                        JOptionPane.showMessageDialog(null,
                                                "Has salido del juego con " + virusJugador + " virus restantes.");
                                    }

                                }else if(jug>1 && jug<=4){
                                  String j1 = "", j2 = "", j3 = "", j4 = "";

                                    
                                    int v1 = 0, v2 = 0, v3 = 0, v4 = 0;

                                    
                                    int s1 = 0, s2 = 0, s3 = 0, s4 = 0, s5 = 0, s6 = 0;
                                    int cap1 = 1, cap2 = 2, cap3 = 3, cap4 = 4, cap5 = 5;
                                    int turno = 1;
                                    boolean ganador = false;
                                    Random random = new Random();
                                    j1 = JOptionPane.showInputDialog("Nombre del Jugador 1:");
                                    j2 = JOptionPane.showInputDialog("Nombre del Jugador 2:");
                                    if (jug >= 3){
                                        j3 = JOptionPane.showInputDialog("Nombre del Jugador 3:");
                                    }
                                    if (jug == 4){
                                        j4 = JOptionPane.showInputDialog("Nombre del Jugador 4:");
                                    }

                                    
                                    if (j1.equals("")){
                                        j1 = "Jugador 1";
                                    }
                                    if (j2.equals("")){
                                        j2 = "Jugador 2";
                                    }
                                    if (jug >= 3 && j3.equals("")){
                                        j3 = "Jugador 3";
                                    }
                                    if (jug == 4 && j4.equals("")){
                                        j4 = "Jugador 4";
                                    }

                                    
                                    v1 = 5;
                                    v2 = 5;
                                    if (jug >= 3){
                                        v3 = 5;
                                    }
                                    if (jug == 4){
                                        v4 = 5;
                                    }


                                    
                                    while (!ganador) {

                                        String nombre = "";
                                        int virus = 0;

                                        if (turno == 1) {
                                            nombre = j1;
                                            virus = v1; 
                                        }
                                        else if (turno == 2) {
                                            nombre = j2;
                                            virus = v2;
                                        }
                                        else if (turno == 3) {
                                            nombre = j3;
                                            virus = v3;
                                        }
                                        else if (turno == 4) {
                                            nombre = j4;
                                            virus = v4; 
                                        }

                                        if (virus == 0) {
                                            JOptionPane.showMessageDialog(null, nombre + " ha neutralizado todos sus virus y gana!!!!!");
                                            ganador = true;
                                            break;
                                        }

                                        JOptionPane.showMessageDialog(null,
                                            "Turno de: " + nombre + "\n\n" +
                                            j1 + ": " + v1 + " virus\n" +
                                            j2 + ": " + v2 + " virus\n" +
                                            (jug >= 3 ? j3 + ": " + v3 + " virus\n" : "") +
                                            (jug == 4 ? j4 + ": " + v4 + " virus\n" : "") +
                                            "\nServidores:\n" +
                                            "S1 [" + s1 + "/" + cap1 + "]\n" +
                                            "S2 [" + s2 + "/" + cap2 + "]\n" +
                                            "S3 [" + s3 + "/" + cap3 + "]\n" +
                                            "S4 [" + s4 + "/" + cap4 + "]\n" +
                                            "S5 [" + s5 + "/" + cap5 + "]\n" +
                                            "S6 [" + s6 + "/∞]\n"
                                        );

                                        int dado = random.nextInt(6) + 1;
                                        JOptionPane.showMessageDialog(null, nombre + " lanza el dado y sale: " + dado);

                                        int servidor = dado;
                                        int capacidad = servidor;
                                        int actual = 0;

                                        
                                        if (dado == 6) {
                                            s6=s6+1;
                                            virus=virus-1;

                                            if (turno == 1){
                                                v1 = virus;
                                            }
                                            if (turno == 2){
                                                v2 = virus;
                                            }
                                            if (turno == 3){
                                                v3 = virus;
                                            }
                                            if (turno == 4){
                                                v4 = virus;
                                            }

                                            if (virus == 0) {
                                                JOptionPane.showMessageDialog(null, "¡" + nombre + " ganó!");

                                                ganador = true;
                                            }

                                        } else {

                                            
                                            if (servidor == 1){
                                                actual = s1;
                                            }
                                            else if (servidor == 2){
                                                actual = s2;
                                            }
                                            else if (servidor == 3){
                                                actual = s3;
                                            }
                                            else if (servidor == 4){
                                                actual = s4;
                                            }
                                            else if (servidor == 5){
                                                actual = s5;
                                            }

                                            
                                            if (actual >= capacidad) {
                                                virus += actual;

                                                if (servidor == 1){
                                                    s1 = 0;
                                                }
                                                else if (servidor == 2){
                                                    s2 = 0;
                                                }
                                                else if (servidor == 3){
                                                    s3 = 0;
                                                }
                                                else if (servidor == 4){
                                                    s4 = 0;
                                                }
                                                else if (servidor == 5){
                                                    s5 = 0;
                                                }

                                                JOptionPane.showMessageDialog(null,
                                                    "¡Servidor " + servidor + " colapsó!\n" +
                                                    "Recuperas " + actual + " virus.\n" +
                                                    "Pierdes el turno."
                                                );

                                            } else {
                                                actual=actual+1;
                                                virus=virus-1;

                                                if (servidor == 1){
                                                    s1 = actual;
                                                }
                                                else if (servidor == 2){
                                                    s2 = actual;
                                                }
                                                else if (servidor == 3){
                                                    s3 = actual;
                                                }
                                                else if (servidor == 4){
                                                    s4 = actual;
                                                }
                                                else if (servidor == 5){
                                                    s5 = actual;
                                                }

                                                if (virus == 0) {
                                                    JOptionPane.showMessageDialog(null, "¡" + nombre + " ganó!");
                                                    ganador = true;
                                                }
                                            }

                                            
                                            if (turno == 1){
                                                v1 = virus;
                                            }
                                            else if (turno == 2){
                                                v2 = virus;
                                            }
                                            else if (turno == 3){
                                                v3 = virus;
                                            }
                                            else if (turno == 4){
                                                v4 = virus;
                                            }
                                        }

                                        
                                        turno=turno+1;
                                        if (turno > jug){
                                            turno = 1;
                                        }
                                    }  
                                    
                                                
                                            
                                        
                                    
            
                                            
                                        
                                }
                                   break;
                             case 3:
                                   if(jug==1){
                                   Random random = new Random();

                                    
                                    int s1 = 0;
                                    int s2 = 0;
                                    int s3 = 0;
                                    int s4 = 0;
                                    int s5 = 0;
                                    int s6 = 0; 

                                    
                                    int cap1 = 1;
                                    int cap2 = 2;
                                    int cap3 = 3;
                                    int cap4 = 4;
                                    int cap5 = 5;
                                    


                                    int virusJugador = 8;


                                    boolean salir = false;

                                    while (!salir && virusJugador > 0) {

                                        
                                        String estado = "Estado actual:\n"
                                                + "Virus restantes del jugador: " + virusJugador + "\n\n"
                                                + "Servidor 1 [" + s1 + "/" + cap1 + "]\n"
                                                + "Servidor 2 [" + s2 + "/" + cap2 + "]\n"
                                                + "Servidor 3 [" + s3 + "/" + cap3 + "]\n"
                                                + "Servidor 4 [" + s4 + "/" + cap4 + "]\n"
                                                + "Servidor 5 [" + s5 + "/" + cap5 + "]\n"
                                                + "Servidor 6 [" + s6 + "/∞]\n\n"
                                                + "Se lanzará el dado...";
                                        JOptionPane.showMessageDialog(null, estado);

                                        int dado = random.nextInt(6) + 1; // 1..6
                                        JOptionPane.showMessageDialog(null, "Salió el número: " + dado);

                                        if (dado == 6) {
                                            
                                            if (virusJugador > 0) {
                                                s6=s6+1;
                                                virusJugador=virusJugador-1;
                                                JOptionPane.showMessageDialog(null,
                                                        "Colocas un virus en el servidor 6.\n"
                                                      + "Servidor 6 ahora tiene " + s6 + " virus.\n"
                                                      + "Te quedan " + virusJugador + " virus por neutralizar.");
                                            }
                                        } else {
                                            
                                            switch (dado) {
                                                case 1:
                                                    if (s1 >= cap1) {
                                                        int liberados = s1;
                                                        s1 = 0;
                                                        virusJugador += liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 1 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                        s1=s1+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 1.\n"
                                                              + "Servidor 1: " + s1 + "/" + cap1 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;

                                                case 2:
                                                    if (s2 >= cap2) {
                                                        int liberados = s2;
                                                        s2 = 0;
                                                        virusJugador= virusJugador+ liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 2 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                        s2=s2+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 2.\n"
                                                              + "Servidor 2: " + s2 + "/" + cap2 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;

                                                case 3:
                                                    if (s3 >= cap3) {
                                                        int liberados = s3;
                                                        s3 = 0;
                                                        virusJugador += liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 3 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                         s3=s3+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 3.\n"
                                                              + "Servidor 3: " + s3 + "/" + cap3 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;

                                                case 4:
                                                    if (s4 >= cap4) {
                                                        int liberados = s4;
                                                        s4 = 0;
                                                        virusJugador += liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 4 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                         s4=s4+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 4.\n"
                                                              + "Servidor 4: " + s4 + "/" + cap4 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;

                                                case 5:
                                                    if (s5 >= cap5) {
                                                        int liberados = s5;
                                                        s5 = 0;
                                                        virusJugador += liberados;
                                                        JOptionPane.showMessageDialog(null,
                                                                "¡El servidor 5 está saturado y colapsa!\n"
                                                              + "Se liberan " + liberados + " virus.\n"
                                                              + "Ahora tienes " + virusJugador + " virus.\n"
                                                              + "Pierdes el turno.");
                                                    } else {
                                                         s5=s5+1;
                                                        virusJugador=virusJugador-1;
                                                        JOptionPane.showMessageDialog(null,
                                                                "Colocas 1 virus en el servidor 5.\n"
                                                              + "Servidor 5: " + s5 + "/" + cap5 + "\n"
                                                              + "Te quedan " + virusJugador + " virus.");
                                                    }
                                                    break;
                                            }
                                        }

                                        
                                        
                                    }

                                    if (virusJugador == 0) {
                                        JOptionPane.showMessageDialog(null,
                                                "¡Has neutralizado todos tus virus!\nFin del juego.");
                                    } else {
                                        JOptionPane.showMessageDialog(null,
                                                "Has salido del juego con " + virusJugador + " virus restantes.");
                                    }

                                }else if(jug>1 && jug<=4){
                                  String j1 = "", j2 = "", j3 = "", j4 = "";

                                    
                                    int v1 = 0, v2 = 0, v3 = 0, v4 = 0;

                                    
                                    int s1 = 0, s2 = 0, s3 = 0, s4 = 0, s5 = 0, s6 = 0;
                                    int cap1 = 1, cap2 = 2, cap3 = 3, cap4 = 4, cap5 = 5;
                                    int turno = 1;
                                    boolean ganador = false;
                                    Random random = new Random();
                                    j1 = JOptionPane.showInputDialog("Nombre del Jugador 1:");
                                    j2 = JOptionPane.showInputDialog("Nombre del Jugador 2:");
                                    if (jug >= 3){
                                        j3 = JOptionPane.showInputDialog("Nombre del Jugador 3:");
                                    }
                                    if (jug == 4){
                                        j4 = JOptionPane.showInputDialog("Nombre del Jugador 4:");
                                    }

                                    
                                    if (j1.equals("")){
                                        j1 = "Jugador 1";
                                    }
                                    if (j2.equals("")){
                                        j2 = "Jugador 2";
                                    }
                                    if (jug >= 3 && j3.equals("")){
                                        j3 = "Jugador 3";
                                    }
                                    if (jug == 4 && j4.equals("")){
                                        j4 = "Jugador 4";
                                    }

                                    
                                    v1 = 8;
                                    v2 = 8;
                                    if (jug >= 3){
                                        v3 = 8;
                                    }
                                    if (jug == 4){
                                        v4 = 8;
                                    }


                                    
                                    while (!ganador) {

                                        String nombre = "";
                                        int virus = 0;

                                        if (turno == 1) {
                                            nombre = j1;
                                            virus = v1; 
                                        }
                                        else if (turno == 2) {
                                            nombre = j2;
                                            virus = v2;
                                        }
                                        else if (turno == 3) {
                                            nombre = j3;
                                            virus = v3;
                                        }
                                        else if (turno == 4) {
                                            nombre = j4;
                                            virus = v4; 
                                        }

                                        if (virus == 0) {
                                            JOptionPane.showMessageDialog(null, nombre + " ha neutralizado todos sus virus y gana!!!!!");
                                            ganador = true;
                                            break;
                                        }

                                        JOptionPane.showMessageDialog(null,
                                            "Turno de: " + nombre + "\n\n" +
                                            j1 + ": " + v1 + " virus\n" +
                                            j2 + ": " + v2 + " virus\n" +
                                            (jug >= 3 ? j3 + ": " + v3 + " virus\n" : "") +
                                            (jug == 4 ? j4 + ": " + v4 + " virus\n" : "") +
                                            "\nServidores:\n" +
                                            "S1 [" + s1 + "/" + cap1 + "]\n" +
                                            "S2 [" + s2 + "/" + cap2 + "]\n" +
                                            "S3 [" + s3 + "/" + cap3 + "]\n" +
                                            "S4 [" + s4 + "/" + cap4 + "]\n" +
                                            "S5 [" + s5 + "/" + cap5 + "]\n" +
                                            "S6 [" + s6 + "/∞]\n"
                                        );

                                        int dado = random.nextInt(6) + 1;
                                        JOptionPane.showMessageDialog(null, nombre + " lanza el dado y sale: " + dado);

                                        int servidor = dado;
                                        int capacidad = servidor;
                                        int actual = 0;

                                        
                                        if (dado == 6) {
                                            s6=s6+1;
                                            virus=virus-1;

                                            if (turno == 1){
                                                v1 = virus;
                                            }
                                            if (turno == 2){
                                                v2 = virus;
                                            }
                                            if (turno == 3){
                                                v3 = virus;
                                            }
                                            if (turno == 4){
                                                v4 = virus;
                                            }

                                            if (virus == 0) {
                                                JOptionPane.showMessageDialog(null, "¡" + nombre + " ganó!");

                                                ganador = true;
                                            }

                                        } else {

                                            
                                            if (servidor == 1){
                                                actual = s1;
                                            }
                                            else if (servidor == 2){
                                                actual = s2;
                                            }
                                            else if (servidor == 3){
                                                actual = s3;
                                            }
                                            else if (servidor == 4){
                                                actual = s4;
                                            }
                                            else if (servidor == 5){
                                                actual = s5;
                                            }

                                            
                                            if (actual >= capacidad) {
                                                virus += actual;

                                                if (servidor == 1){
                                                    s1 = 0;
                                                }
                                                else if (servidor == 2){
                                                    s2 = 0;
                                                }
                                                else if (servidor == 3){
                                                    s3 = 0;
                                                }
                                                else if (servidor == 4){
                                                    s4 = 0;
                                                }
                                                else if (servidor == 5){
                                                    s5 = 0;
                                                }

                                                JOptionPane.showMessageDialog(null,
                                                    "¡Servidor " + servidor + " colapsó!\n" +
                                                    "Recuperas " + actual + " virus.\n" +
                                                    "Pierdes el turno."
                                                );

                                            } else {
                                                actual=actual+1;
                                                virus=virus-1;

                                                if (servidor == 1){
                                                    s1 = actual;
                                                }
                                                else if (servidor == 2){
                                                    s2 = actual;
                                                }
                                                else if (servidor == 3){
                                                    s3 = actual;
                                                }
                                                else if (servidor == 4){
                                                    s4 = actual;
                                                }
                                                else if (servidor == 5){
                                                    s5 = actual;
                                                }

                                                if (virus == 0) {
                                                    JOptionPane.showMessageDialog(null, "¡" + nombre + " ganó!");
                                                    ganador = true;
                                                }
                                            }

                                            
                                            if (turno == 1){
                                                v1 = virus;
                                            }
                                            else if (turno == 2){
                                                v2 = virus;
                                            }
                                            else if (turno == 3){
                                                v3 = virus;
                                            }
                                            else if (turno == 4){
                                                v4 = virus;
                                            }
                                        }

                                        
                                        turno=turno+1;
                                        if (turno > jug){
                                            turno = 1;
                                        }
                                    }  
                                    
                                                
                                            
                                        
                                    
            
                                            
                                        
                                }
                                   break;
                         }
                         break;
                        case 2:
                           String bien2=
                             "*******************************************************************\n"
                           + "                            BIENVENIDO                                \n"
                            +"                       A PUNTO Y FAMA PARA EL   \n"
                            +"                          HACKING ETICO\n"
                           
                            +"*******************************************************************\n";
                         JOptionPane.showMessageDialog(null, bien2);
                         String reglas2=
                             "*******************************************************************\n"
                           + "                       REGLAS DEL JUEGO   \n"
                             +"*******************************************************************\n"
                            +"1.Adivinar un código secreto de 4 dígitos distintos generado por la computadora..\n"
                            +"2.La computadora genera un código de 4 dígitos sin repetir.\n"
                            +"3.El jugador intenta adivinar el código ingresando un número también de 4 dígitos.\n"
                            +"4.Después de cada intento, el sistema indica:\n" 
                                +"Fama: dígito correcto y en la posición correcta.\n" 
                                +"Punto: dígito correcto, pero en posición diferente.\n"
                            +"5.Evaluación de seguridad:\n" 
                            +"Según la cantidad de intentos que el jugador necesite para descifrar el código:\n" 
                            +"1–3 intentos: muy inseguro\n" 
                            +"4–6: débil\n" 
                            +"7–10: moderado\n" 
                            +"11–20: seguro\n" 
                            +"21 o más: muy seguro\n"
                            
                            ; 
                            JOptionPane.showMessageDialog(null, reglas2);
                            String modo="*******************************************************************\n"
                                    + "                             MODO DE JUEGO\n "
                                    + "*******************************************************************\n"
                                    + "1. normal(con pistas de cuales digitos son fama)\n"
                                    + "2. hardcore(nada mas te dicen cuantos digitos son fama o punto"
                                    + "selecciona una opcion";
                           int modo1=Integer.parseInt(JOptionPane.showInputDialog(null, modo));
                            switch(modo1){
                               
                                case 1:
                                Random r = new Random();
                            String codigo = "";

                            while (codigo.length() < 4) {
                                
                                char dig = (char) ('0' + r.nextInt(10));

                                
                                if (codigo.indexOf(dig) == -1) {
                                    codigo=codigo+dig;
                                }
                            }
                            boolean ganado = false;
                            int intentos = 0;
                            boolean okNumeros = true;
                            while (!ganado) {
                                String digitosFama = "";

                                String intento = JOptionPane.showInputDialog("Ingresa un número de 4 dígitos distintos:");

                                if (intento == null) {
                                    JOptionPane.showMessageDialog(null, "Juego cancelado.");
                                    return;
                                }
                                if (intento.length() != 4) {
                                JOptionPane.showMessageDialog(null, "Debe tener exactamente 4 dígitos.");
                                continue;
                                }
                                 okNumeros=true;
                                for (int i = 0; i < 4; i++) {
                                    if (!Character.isDigit(intento.charAt(i))) {
                                        okNumeros = false;
                
                                    }
                                }
                            
                             if (!okNumeros) {
                             JOptionPane.showMessageDialog(null, "Solo se permiten dígitos.");
                             continue;
                            }
                             char a = intento.charAt(0);
                             char b = intento.charAt(1);
                             char c = intento.charAt(2);
                             char d = intento.charAt(3);

                             if (a == b || a == c || a == d || b == c || b == d || c == d) {
                                    JOptionPane.showMessageDialog(null, "Los dígitos no pueden repetirse.");
                                    continue;
                                }
                             intentos=intentos+1;

                            int famas = 0;
                            int puntos = 0;

                            
                            char c1 = codigo.charAt(0);
                            char c2 = codigo.charAt(1);
                            char c3 = codigo.charAt(2);
                            char c4 = codigo.charAt(3);

                            
                            char i1 = intento.charAt(0);
                            char i2 = intento.charAt(1);
                            char i3 = intento.charAt(2);
                            char i4 = intento.charAt(3);

                            
                            if (c1 == i1) {
                                famas++;
                                digitosFama =digitosFama+ i1 + " ";
                            }
                            if (c2 == i2) {
                                famas++;
                                digitosFama =digitosFama + i2 + " ";
                            }
                            if (c3 == i3) {
                                famas++;
                                digitosFama =digitosFama+ i3 + " ";
                            }
                            if (c4 == i4) {
                                famas++;
                                digitosFama=digitosFama+i4 + " ";
                            }

                            
                            if (c1 == i2 || c1 == i3 || c1 == i4){
                                puntos=puntos+1;
                            }
                            if (c2 == i1 || c2 == i3 || c2 == i4){
                                puntos=puntos+1;
                            }
                            if (c3 == i1 || c3 == i2 || c3 == i4){
                                puntos=puntos+1;
                            }
                            if (c4 == i1 || c4 == i2 || c4 == i3){
                                puntos=puntos+1;
                            }

                            
                            if (famas == 4) {
                                ganado = true;

                                String nivel = "";
                                if (intentos <= 3){
                                    nivel = "Muy inseguro";
                                }
                                else if (intentos <= 6){
                                    nivel = "Débil";
                                }
                                else if (intentos <= 10){
                                    nivel = "Moderado";
                                }
                                else if (intentos <= 20){
                                    nivel = "Seguro";
                                }
                                else{
                                    nivel = "Muy seguro";
                                }

                                JOptionPane.showMessageDialog(null,
                                        "¡Adivinaste el código!\n" +
                                        "Código: " + codigo + "\n" +
                                        "Intentos: " + intentos + "\n" +
                                        "Nivel de seguridad: " + nivel);
                            } else {
                                String mensaje = "Famas: " + famas + "\n";

                                if (famas > 0) {
                                    mensaje=mensaje+ "Dígitos acertados en la posición correcta: " + digitosFama + "\n";
                                } else {
                                    mensaje =mensaje+ "No acertaste ningún dígito en la posición correcta.\n";
                                }

                                mensaje += "Puntos: " + puntos;

                                JOptionPane.showMessageDialog(null, mensaje);
                            }
                        
    
                            
                    
                            }
                            break;
                                case 2:
                                 r = new Random();
                                 codigo = "";

                            while (codigo.length() < 4) {
                                
                                char dig = (char) ('0' + r.nextInt(10));

                                
                                if (codigo.indexOf(dig) == -1) {
                                    codigo=codigo+ dig;
                                }
                            }
                             ganado = false;
                             intentos = 0;
                             okNumeros = true;
                            while (!ganado) {
                                String digitosFama = "";

                                String intento = JOptionPane.showInputDialog("Ingresa un número de 4 dígitos distintos:");

                                if (intento == null) {
                                    JOptionPane.showMessageDialog(null, "Juego cancelado.");
                                    return;
                                }
                                if (intento.length() != 4) {
                                JOptionPane.showMessageDialog(null, "Debe tener exactamente 4 dígitos.");
                                continue;
                                }
                                 okNumeros=true;
                                for (int i = 0; i < 4; i++) {
                                    if (!Character.isDigit(intento.charAt(i))) {
                                        okNumeros = false;
                
                                    }
                                }
                            
                             if (!okNumeros) {
                             JOptionPane.showMessageDialog(null, "Solo se permiten dígitos.");
                             continue;
                            }
                             char a = intento.charAt(0);
                             char b = intento.charAt(1);
                             char c = intento.charAt(2);
                             char d = intento.charAt(3);

                             if (a == b || a == c || a == d || b == c || b == d || c == d) {
                                    JOptionPane.showMessageDialog(null, "Los dígitos no pueden repetirse.");
                                    continue;
                                }
                             intentos=intentos+1;

                            int famas = 0;
                            int puntos = 0;

                            
                            char c1 = codigo.charAt(0);
                            char c2 = codigo.charAt(1);
                            char c3 = codigo.charAt(2);
                            char c4 = codigo.charAt(3);

                            
                            char i1 = intento.charAt(0);
                            char i2 = intento.charAt(1);
                            char i3 = intento.charAt(2);
                            char i4 = intento.charAt(3);

                            
                            if (c1 == i1){
                                famas=famas+1;
                            }
                            if (c2 == i2){
                                famas=famas+1;
                            }
                            if (c3 == i3){
                                famas=famas+1;
                            }
                            if (c4 == i4){
                                famas=famas+1;
                            }

                            
                            if (c1 == i2 || c1 == i3 || c1 == i4){
                                puntos=puntos+1;
                            }
                            if (c2 == i1 || c2 == i3 || c2 == i4){
                                puntos=puntos+1;
                            }
                            if (c3 == i1 || c3 == i2 || c3 == i4){
                                puntos=puntos+1;
                            }
                            if (c4 == i1 || c4 == i2 || c4 == i3){
                                puntos=puntos+1;
                            }

                            
                            if (famas == 4) {
                                ganado = true;

                                String nivel = "";
                                if (intentos <= 3){
                                    nivel = "Muy inseguro";
                                }
                                else if (intentos <= 6){
                                    nivel = "Débil";
                                }
                                else if (intentos <= 10){
                                    nivel = "Moderado";
                                }
                                else if (intentos <= 20){
                                    nivel = "Seguro";
                                }
                                else{
                                    nivel = "Muy seguro";
                                }

                                JOptionPane.showMessageDialog(null,
                                        "¡Adivinaste el código!\n" +
                                        "Código: " + codigo + "\n" +
                                        "Intentos: " + intentos + "\n" +
                                        "Nivel de seguridad: " + nivel);
                            } else {
                                JOptionPane.showMessageDialog(null,
                                    "Famas: " + famas +
                                    "\nPuntos: " + puntos);
                            }
                        
    
                            
                    
                            }   
                            }
                    
                            
                    
                            break;
                        case 3:
                          String bien3=
                             "*******************************************************************\n"
                           + "                            BIENVENIDO                                \n"
                            +"                          A LA MARGARITA  \n"
                           
                            +"*******************************************************************\n";
                         JOptionPane.showMessageDialog(null, bien3);
                         String reglas3=
                             "*******************************************************************\n"
                           + "                       REGLAS DEL JUEGO   \n"
                             +"*******************************************************************\n"
                            +"1. Los jugadores retiran fichas de una flor con 9 pétalos. Gana quien retire la última ficha.\n"
                            +"2. Se coloca una ficha en cada uno de los 9 pétalos de la margarita.\n"
                            +"3. Juegan dos jugadores. En cada turno, el jugador puede retirar:\n" 
                            +"Una ficha  "
                            + "Dos fichas, siempre que las dos estén en pétalos contiguos.\n"
                            +"4. No se pueden retirar fichas de pétalos vacíos.\n" 
                            +"No se pueden retirar dos fichas que no sean adyacentes.\n"
                            +"5. El jugador que toma la última ficha disponible es el ganador.\n"
                            +"6. El juego es exclusivamente para 2 jugadores, 1v1.\n"
                            
                            ;
                         
                         JOptionPane.showMessageDialog(null, reglas3);
                            int p1 = 0, p2 = 0, p3 = 0, p4 = 0, p5 = 0, p6 = 0, p7 = 0, p8 = 0, p9 = 0;
                            int fichasRestantes = 9;
                            int turno = 1; 
                             while (fichasRestantes > 0) {

                                    int jugador = (turno % 2 != 0) ? 1 : 2;

                                    String tablero = "\nPétalos (0 = con ficha, 1/2 = ya retirado):\n"
                                            + p1 + "  " + p2 + "  " + p3 + "\n"
                                            + p4 + "  " + p5 + "  " + p6 + "\n"
                                            + p7 + "  " + p8 + "  " + p9 + "\n";

                                    int cantidad = 0;

                                    // Preguntar cuántas fichas retirar
                                    while (true) {
                                        try {
                                            cantidad = Integer.parseInt(JOptionPane.showInputDialog(
                                                    "Turno del JUGADOR " + jugador + "\n"
                                                    + "Fichas restantes: " + fichasRestantes + "\n"
                                                    + tablero
                                                    + "\n¿Cuántas fichas desea retirar (1 o 2)?"));
                                        } catch (Exception e) {
                                            continue;
                                        }

                                        if (cantidad == 1) break;
                                        if (cantidad == 2 && fichasRestantes >= 2) break;

                                        JOptionPane.showMessageDialog(null, "Opción inválida.");
                                    }

                                   
                                    if (cantidad == 1) {

                                        boolean valido = false;

                                        while (!valido) {

                                            int pos = -1;

                                            while (pos < 1 || pos > 9) {
                                                try {
                                                    pos = Integer.parseInt(JOptionPane.showInputDialog("¿Qué pétalo desea retirar (1-9)?"));
                                                } catch (Exception e) {
                                                    pos = -1;
                                                }
                                            }

                                            // verificar si está libre
                                            boolean libre = false;

                                            switch (pos) {
                                                case 1: libre = (p1 == 0); break;
                                                case 2: libre = (p2 == 0); break;
                                                case 3: libre = (p3 == 0); break;
                                                case 4: libre = (p4 == 0); break;
                                                case 5: libre = (p5 == 0); break;
                                                case 6: libre = (p6 == 0); break;
                                                case 7: libre = (p7 == 0); break;
                                                case 8: libre = (p8 == 0); break;
                                                case 9: libre = (p9 == 0); break;
                                            }

                                            if (!libre) {
                                                JOptionPane.showMessageDialog(null, "Ese pétalo ya está vacío.");
                                                continue;
                                            }

                                            // marcar pétalo
                                            switch (pos) {
                                                case 1: p1 = jugador; break;
                                                case 2: p2 = jugador; break;
                                                case 3: p3 = jugador; break;
                                                case 4: p4 = jugador; break;
                                                case 5: p5 = jugador; break;
                                                case 6: p6 = jugador; break;
                                                case 7: p7 = jugador; break;
                                                case 8: p8 = jugador; break;
                                                case 9: p9 = jugador; break;
                                            }

                                            fichasRestantes--;
                                            valido = true;
                                        }

                                    }

                                   
                                    else {

                                        boolean valido = false;

                                        while (!valido) {

                                            int pos1 = -1, pos2 = -1;

                                            // pedir posiciones
                                            while (pos1 < 1 || pos1 > 9) {
                                                try {
                                                    pos1 = Integer.parseInt(JOptionPane.showInputDialog("Primera posición (1-9):"));
                                                } catch (Exception e) {
                                                    pos1 = -1;
                                                }
                                            }

                                            while (pos2 < 1 || pos2 > 9) {
                                                try {
                                                    pos2 = Integer.parseInt(JOptionPane.showInputDialog("Segunda posición (1-9):"));
                                                } catch (Exception e) {
                                                    pos2 = -1;
                                                }
                                            }

                                            if (pos1 == pos2) {
                                                JOptionPane.showMessageDialog(null, "Debe elegir dos pétalos distintos.");
                                                continue;
                                            }

                                            
                                            boolean contiguas =
                                                    Math.abs(pos1 - pos2) == 1 ||
                                                    (pos1 == 1 && pos2 == 9) ||
                                                    (pos1 == 9 && pos2 == 1);

                                            if (!contiguas) {
                                                JOptionPane.showMessageDialog(null, "Los pétalos NO son contiguos.");
                                                continue;
                                            }

                                            
                                            boolean libre1 = false, libre2 = false;

                                            switch (pos1) {
                                                case 1: libre1 = (p1 == 0); break;
                                                case 2: libre1 = (p2 == 0); break;
                                                case 3: libre1 = (p3 == 0); break;
                                                case 4: libre1 = (p4 == 0); break;
                                                case 5: libre1 = (p5 == 0); break;
                                                case 6: libre1 = (p6 == 0); break;
                                                case 7: libre1 = (p7 == 0); break;
                                                case 8: libre1 = (p8 == 0); break;
                                                case 9: libre1 = (p9 == 0); break;
                                            }

                                            switch (pos2) {
                                                case 1: libre2 = (p1 == 0); break;
                                                case 2: libre2 = (p2 == 0); break;
                                                case 3: libre2 = (p3 == 0); break;
                                                case 4: libre2 = (p4 == 0); break;
                                                case 5: libre2 = (p5 == 0); break;
                                                case 6: libre2 = (p6 == 0); break;
                                                case 7: libre2 = (p7 == 0); break;
                                                case 8: libre2 = (p8 == 0); break;
                                                case 9: libre2 = (p9 == 0); break;
                                            }

                                            if (!libre1 || !libre2) {
                                                JOptionPane.showMessageDialog(null, "Alguno de los pétalos ya está vacío.");
                                                continue;
                                            }

                                            
                                            switch (pos1) {
                                                case 1: p1 = jugador; break;
                                                case 2: p2 = jugador; break;
                                                case 3: p3 = jugador; break;
                                                case 4: p4 = jugador; break;
                                                case 5: p5 = jugador; break;
                                                case 6: p6 = jugador; break;
                                                case 7: p7 = jugador; break;
                                                case 8: p8 = jugador; break;
                                                case 9: p9 = jugador; break;
                                            }

                                            switch (pos2) {
                                                case 1: p1 = jugador; break;
                                                case 2: p2 = jugador; break;
                                                case 3: p3 = jugador; break;
                                                case 4: p4 = jugador; break;
                                                case 5: p5 = jugador; break;
                                                case 6: p6 = jugador; break;
                                                case 7: p7 = jugador; break;
                                                case 8: p8 = jugador; break;
                                                case 9: p9 = jugador; break;
                                            }

                                            fichasRestantes=fichasRestantes - 2;
                                            valido = true;
                                        }
                                    }

                                    
                                    if (fichasRestantes == 0) {
                                        JOptionPane.showMessageDialog(null,
                                                "¡El jugador " + jugador + " tomó la última ficha!\n" +
                                                "🏆 ¡JUGADOR " + jugador + " GANA!");
                                    }

                                    turno=turno+1;
                                }
    }

                    break;
                    case 2:
                         Scanner leer = new Scanner(System.in);
                    int opMat;

                    
                        System.out.println("\n==================================================");
                        System.out.println("            PROCESOS MATEMÁTICOS ");
                        System.out.println("==================================================");
                        System.out.println("1. Multiplicación Rusa");
                        System.out.println("2. Clave de un número");
                        System.out.println("3. Funciones trigonométricas (Taylor)");
                        System.out.println("4. Salir del programa");
                        System.out.println("--------------------------------------------------");
                        System.out.print("Seleccione una opción: ");

                        opMat = leer.nextInt();

                        switch (opMat) {


                            case 1: {

                                int numero1, numero2, signo, multiplicador, multiplicando, suma;

                                System.out.println("\n--------------------------------------------------");
                                System.out.println("            MULTIPLICACIÓN RUSA");
                                System.out.println("--------------------------------------------------");

                                System.out.print("Ingrese el primer número entero: ");
                                numero1 = leer.nextInt();

                                System.out.print("Ingrese el segundo número entero: ");
                                numero2 = leer.nextInt();

                                signo = 1;
                                if ((numero1 < 0 && numero2 > 0) || (numero1 > 0 && numero2 < 0)) {
                                    signo = -1;
                                }

                                multiplicador = numero1;
                                if (multiplicador < 0) {
                                    multiplicador = multiplicador * -1;
                                }

                                multiplicando = numero2;
                                if (multiplicando < 0) {
                                    multiplicando = multiplicando * -1;
                                }

                                suma = 0;

                                System.out.println("\nMultiplicador\tMultiplicando\t¿Se suma?");

                                while (multiplicador > 0) {

                                    System.out.print(multiplicador + "\t\t" + multiplicando + "\t\t");

                                    if (multiplicador % 2 != 0) {
                                        suma = suma + multiplicando;
                                        System.out.println("SÍ");
                                    } else {
                                        System.out.println("NO");
                                    }

                                    multiplicador = multiplicador / 2;
                                    multiplicando = multiplicando * 2;
                                }

                                suma = suma * signo;

                                System.out.println("\n RESULTADO FINAL: " + suma);
                                System.out.println(" Verificación (*): " + (numero1 * numero2));

                                break;
                            }

                            case 2: {

                                int numero, posicion;
                                long numeroTrabajo, digito, sumaClave, clave;

                                System.out.println("\n--------------------------------------------------");
                                System.out.println("            CLAVE DE UN NÚMERO");
                                System.out.println("--------------------------------------------------");

                                System.out.print("Ingrese un número entero: ");
                                numero = leer.nextInt();

                                if (numero < 0) {
                                    System.out.println("\n El número es negativo.");
                                    System.out.println(" La clave es: -1");
                                } else {

                                    numeroTrabajo = numero;
                                    posicion = 2;
                                    sumaClave = 0;

                                    System.out.println("\nDetalle del cálculo:");
                                    System.out.println("Dígito x posición → aporte a la suma");

                                    while (numeroTrabajo > 0) {
                                        digito = numeroTrabajo % 10;

                                        System.out.println(digito + " x " + posicion + " = " + (digito * posicion));

                                        sumaClave = sumaClave + (digito * posicion);
                                        numeroTrabajo = numeroTrabajo / 10;
                                        posicion = posicion + 1;
                                    }

                                    clave = sumaClave % 10;

                                    System.out.println("\nSuma total = " + sumaClave);
                                    System.out.println(" La clave del número es: " + clave);
                                }

                                break;
                            }

                            case 3: {

                                int terminos, n, i, exponente, opcionTrig, signo;
                                double grados, x, potencia, factorial, termino, sumaSeno, sumaCoseno;
                                double senAprox, cosAprox, tanAprox, cotAprox, secAprox, cscAprox;

                                System.out.println("\n--------------------------------------------------");
                                System.out.println("   FUNCIONES TRIGONOMÉTRICAS (TAYLOR)");
                                System.out.println("--------------------------------------------------");

                                System.out.print("Ingrese el ángulo en grados: ");
                                grados = leer.nextDouble();

                                System.out.print("Ingrese la cantidad de términos de la serie: ");
                                terminos = leer.nextInt();

                                x = grados * Math.PI / 180.0;

                                sumaSeno = 0;
                                sumaCoseno = 0;

                                for (n = 0; n < terminos; n++) {

                                    exponente = (2 * n) + 1;
                                    potencia = 1;
                                    for (i = 1; i <= exponente; i++) {
                                        potencia = potencia * x;
                                    }

                                    factorial = 1;
                                    for (i = 1; i <= exponente; i++) {
                                        factorial = factorial * i;
                                    }

                                    if (n % 2 == 0) {
                                        signo = 1;
                                    } else {
                                        signo = -1;
                                    }

                                    termino = (signo * potencia) / factorial;
                                    sumaSeno = sumaSeno + termino;

                                    exponente = 2 * n;
                                    potencia = 1;
                                    for (i = 1; i <= exponente; i++) {
                                        potencia = potencia * x;
                                    }

                                    factorial = 1;
                                    for (i = 1; i <= exponente; i++) {
                                        factorial = factorial * i;
                                    }

                                    if (n % 2 == 0) {
                                        signo = 1;
                                    } else {
                                        signo = -1;
                                    }

                                    termino = (signo * potencia) / factorial;
                                    sumaCoseno = sumaCoseno + termino;
                                }

                                senAprox = sumaSeno;
                                cosAprox = sumaCoseno;

                                System.out.println("\nAproximaciones:");
                                System.out.println("sen(" + grados + "°) ≈ " + senAprox);
                                System.out.println("cos(" + grados + "°) ≈ " + cosAprox);

                                System.out.println("\n¿Qué función desea calcular?");
                                System.out.println("1. Seno");
                                System.out.println("2. Coseno");
                                System.out.println("3. Tangente");
                                System.out.println("4. Cotangente");
                                System.out.println("5. Secante");
                                System.out.println("6. Cosecante");
                                System.out.println("7. Todas");
                                System.out.print("Seleccione una opción: ");

                                opcionTrig = leer.nextInt();

                                if (opcionTrig == 1) {
                                    System.out.println("\n sen = " + senAprox);
                                } else if (opcionTrig == 2) {
                                    System.out.println("\n cos = " + cosAprox);
                                } else if (opcionTrig == 3) {
                                    if (cosAprox != 0) {
                                        tanAprox = senAprox / cosAprox;
                                        System.out.println("\n tan = " + tanAprox);
                                    } else {
                                        System.out.println("\n No se puede calcular la tangente (cos = 0)");
                                    }
                                } else if (opcionTrig == 4) {
                                    if (senAprox != 0) {
                                        cotAprox = cosAprox / senAprox;
                                        System.out.println("\n cot = " + cotAprox);
                                    } else {
                                        System.out.println("\n No se puede calcular la cotangente (sen = 0)");
                                    }
                                } else if (opcionTrig == 5) {
                                    if (cosAprox != 0) {
                                        secAprox = 1 / cosAprox;
                                        System.out.println("\n sec = " + secAprox);
                                    } else {
                                        System.out.println("\n No se puede calcular la secante (cos = 0)");
                                    }
                                } else if (opcionTrig == 6) {
                                    if (senAprox != 0) {
                                        cscAprox = 1 / senAprox;
                                        System.out.println("\n csc = " + cscAprox);
                                    } else {
                                        System.out.println("\n No se puede calcular la cosecante (sen = 0)");
                                    }
                                } else if (opcionTrig == 7) {

                                    System.out.println("\n sen = " + senAprox);
                                    System.out.println(" cos = " + cosAprox);

                                    if (cosAprox != 0) {
                                        tanAprox = senAprox / cosAprox;
                                        secAprox = 1 / cosAprox;
                                        System.out.println(" tan = " + tanAprox);
                                        System.out.println(" sec = " + secAprox);
                                    } else {
                                        System.out.println(" tan y sec no aplican (cos = 0)");
                                    }

                                    if (senAprox != 0) {
                                        cotAprox = cosAprox / senAprox;
                                        cscAprox = 1 / senAprox;
                                        System.out.println(" cot = " + cotAprox);
                                        System.out.println(" csc = " + cscAprox);
                                    } else {
                                        System.out.println(" cot y csc no aplican (sen = 0)");
                                    }
                                } else {
                                    System.out.println("\n Opción inválida.");
                                }

                                break;
                            }


                            case 4:
                                System.out.println("\n Gracias por usar Procesos Matemáticos");
                                break;

                            default:
                                System.out.println("\n Opción inválida. Intente de nuevo.");
                        }
                        
                    
                    
                    break;
                     } 






                     }
    }
    
}
